package com.ecommercehub.service.impl;

import com.ecommercehub.dto.OrderDTO;
import com.ecommercehub.dto.OrderItemDTO;
import com.ecommercehub.entity.*;
import com.ecommercehub.exception.ResourceNotFoundException;
import com.ecommercehub.repository.CartRepository;
import com.ecommercehub.repository.OrderRepository;
import com.ecommercehub.repository.UserRepository;
import com.ecommercehub.service.OrderService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Transactional
@Slf4j
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private com.ecommercehub.repository.AddressRepository addressRepository;

    @Override
    public OrderDTO placeOrder(Long addressId) {
        log.info("Placing order for addressId: {}", addressId);
        User user = getCurrentUser();
        Cart cart = cartRepository.findByUser(user)
                .orElseThrow(() -> {
                    log.error("Cart not found for user: {}", user.getEmail());
                    return new RuntimeException("Cart not found");
                });

        if (cart.getItems().isEmpty()) {
            log.warn("Attempted to place order with empty cart for user: {}", user.getEmail());
            throw new RuntimeException("Cart is empty");
        }

        Address address = addressRepository.findById(addressId)
                .orElseThrow(() -> new ResourceNotFoundException("Address", "id", addressId));
        
        if (!address.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Unauthorized address");
        }

        Order order = new Order();
        order.setUser(user);
        order.setOrderDate(LocalDateTime.now());
        order.setStatus(OrderStatus.CREATED);
        order.setTotalAmount(cart.getTotalPrice());
        order.setShippingAddress(address);

        List<OrderItem> orderItems = cart.getItems().stream().map(cartItem -> {
            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);
            orderItem.setProduct(cartItem.getProduct());
            orderItem.setQuantity(cartItem.getQuantity());
            orderItem.setPrice(cartItem.getPrice());
            return orderItem;
        }).collect(Collectors.toList());

        order.getItems().addAll(orderItems);

        Order savedOrder = orderRepository.save(order);

        // Clear Cart
        cart.getItems().clear();
        cart.setTotalPrice(0.0);
        cartRepository.save(cart);

        return mapToDTO(savedOrder);
    }

    @Override
    public OrderDTO getOrderById(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order", "id", id));
        return mapToDTO(order);
    }

    @Override
    public List<OrderDTO> getUserOrders() {
        User user = getCurrentUser();
        List<Order> orders = orderRepository.findByUser(user);
        return orders.stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public OrderDTO updateOrderStatus(Long orderId, String status) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Order", "id", orderId));
        order.setStatus(OrderStatus.valueOf(status.toUpperCase()));
        Order updatedOrder = orderRepository.save(order);
        return mapToDTO(updatedOrder);
    }

    private User getCurrentUser() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    private OrderDTO mapToDTO(Order order) {
        OrderDTO dto = new OrderDTO();
        dto.setId(order.getId());
        dto.setOrderDate(order.getOrderDate());
        dto.setStatus(order.getStatus());
        dto.setTotalAmount(order.getTotalAmount());
        dto.setTransactionId(order.getTransactionId());
        
        if (order.getShippingAddress() != null) {
            com.ecommercehub.dto.AddressDTO addressDTO = new com.ecommercehub.dto.AddressDTO();
            addressDTO.setId(order.getShippingAddress().getId());
            addressDTO.setStreet(order.getShippingAddress().getStreet());
            addressDTO.setCity(order.getShippingAddress().getCity());
            addressDTO.setState(order.getShippingAddress().getState());
            addressDTO.setCountry(order.getShippingAddress().getCountry());
            addressDTO.setZipCode(order.getShippingAddress().getZipCode());
            dto.setShippingAddress(addressDTO);
        }

        dto.setItems(order.getItems().stream().map(item -> {
            OrderItemDTO itemDTO = new OrderItemDTO();
            itemDTO.setId(item.getId());
            itemDTO.setProductId(item.getProduct().getId());
            itemDTO.setProductName(item.getProduct().getName());
            itemDTO.setQuantity(item.getQuantity());
            itemDTO.setPrice(item.getPrice());
            return itemDTO;
        }).collect(Collectors.toList()));
        return dto;
    }
}
