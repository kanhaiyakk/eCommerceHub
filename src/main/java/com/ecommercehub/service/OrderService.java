package com.ecommercehub.service;

import com.ecommercehub.dto.OrderDTO;
import java.util.List;

public interface OrderService {
    OrderDTO placeOrder(Long addressId);
    OrderDTO getOrderById(Long id);
    List<OrderDTO> getUserOrders();
    OrderDTO updateOrderStatus(Long orderId, String status);
}
