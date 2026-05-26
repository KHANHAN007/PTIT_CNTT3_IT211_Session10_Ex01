package com.ex01.service;

import com.ex01.dto.CartItemRequest;
import com.ex01.model.CartItem;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@Slf4j
@Service
public class CartService {
    private final List<CartItem> cartItems = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public CartItem addToCart(CartItemRequest request) {
        log.info("Bắt đầu thêm sản phẩm vào giỏ: userId={}, productId={}, quantity={}",
                request.getUserId(), request.getProductId(), request.getQuantity());

        Optional<CartItem> existingItem = cartItems.stream()
                .filter(item -> item.getUserId().equals(request.getUserId()))
                .filter(item -> item.getProductId().equals(request.getProductId()))
                .findFirst();

        if (existingItem.isPresent()) {
            CartItem item = existingItem.get();
            item.setQuantity(item.getQuantity() + request.getQuantity());

            log.info("Sản phẩm đã tồn tại trong giỏ, cộng dồn số lượng: cartItemId={}, newQuantity={}",
                    item.getId(), item.getQuantity());

            return item;
        }

        CartItem newItem = CartItem.builder()
                .id(idGenerator.getAndIncrement())
                .userId(request.getUserId())
                .productId(request.getProductId())
                .quantity(request.getQuantity())
                .build();

        cartItems.add(newItem);

        log.info("Thêm sản phẩm mới vào giỏ thành công: cartItemId={}", newItem.getId());

        return newItem;
    }

    public List<CartItem> getCartByUserId(String userId) {
        log.info("Lấy danh sách giỏ hàng của userId={}", userId);

        return cartItems.stream()
                .filter(item -> item.getUserId().equals(userId))
                .toList();
    }

    public List<CartItem> getAllCartItems() {
        log.info("Lấy toàn bộ danh sách CartItem");
        return cartItems;
    }

    public CartItem updateCartItem(Long id, CartItemRequest request) {
        log.info("Cập nhật CartItem: id={}", id);

        CartItem item = findById(id);
        item.setUserId(request.getUserId());
        item.setProductId(request.getProductId());
        item.setQuantity(request.getQuantity());

        log.info("Cập nhật CartItem thành công: id={}", id);

        return item;
    }

    public void deleteCartItem(Long id) {
        log.info("Xóa CartItem: id={}", id);

        CartItem item = findById(id);
        cartItems.remove(item);

        log.info("Xóa CartItem thành công: id={}", id);
    }

    public CartItem findById(Long id) {
        return cartItems.stream()
                .filter(item -> item.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Không tìm thấy CartItem với id=" + id));
    }
}