package com.example.ex1ss18.dto;
import lombok.Data;

import java.util.List;

@Data
public class OrderRequest {

    private List<OrderItemRequest> items;
}


