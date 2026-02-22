package com.ecommercehub.service;

import com.ecommercehub.dto.CartDTO;

public interface CartService {
    CartDTO addProductToCart(Long productId, Integer quantity);
    CartDTO getCart();
    CartDTO updateCartItem(Long cartItemId, Integer quantity);
    void removeProductFromCart(Long cartItemId);
}
