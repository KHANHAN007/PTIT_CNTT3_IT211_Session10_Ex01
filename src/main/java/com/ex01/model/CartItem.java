package com.ex01.model;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CartItem {
    private Long id;
    private String userId;
    private String productId;
    private Integer quantity;
}