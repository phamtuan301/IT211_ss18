package com.example.ex1ss18.dto;
import lombok.Data;

@Data
public class OrderItemRequest {

    private Long productId;

    private Integer quantity;
}


