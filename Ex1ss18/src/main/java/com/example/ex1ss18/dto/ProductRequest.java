package com.example.ex1ss18.dto;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductRequest {

    private String name;

    private String description;

    private BigDecimal price;

    private String size;

    private String toppings;
}


