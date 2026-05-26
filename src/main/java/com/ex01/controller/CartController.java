package com.ex01.controller;

import com.ex01.dto.CartItemRequest;
import com.ex01.model.CartItem;
import com.ex01.service.CartService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/cart")
public class CartController {
    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @PostMapping("/add")
    public CartItem addToCart(@Valid @RequestBody CartItemRequest request) {
        log.info("Request thêm sản phẩm vào giỏ: userId={}, productId={}, quantity={}",
                request.getUserId(), request.getProductId(), request.getQuantity());

        return cartService.addToCart(request);
    }

    @GetMapping("/{userId}")
    public List<CartItem> getCartByUserId(@PathVariable String userId) {
        log.info("Request lấy giỏ hàng: userId={}", userId);
        return cartService.getCartByUserId(userId);
    }

    @GetMapping
    public List<CartItem> getAllCartItems() {
        return cartService.getAllCartItems();
    }

    @PutMapping("/{id}")
    public CartItem updateCartItem(@PathVariable Long id,
                                   @Valid @RequestBody CartItemRequest request) {
        return cartService.updateCartItem(id, request);
    }

    @DeleteMapping("/{id}")
    public String deleteCartItem(@PathVariable Long id) {
        cartService.deleteCartItem(id);
        return "Xóa CartItem thành công";
    }
}