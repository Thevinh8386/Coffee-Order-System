package com.example.coffeeordersystem.dto.response;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class OrderToppingResponse {
  private String toppingName;
  private Integer quantity;
  private BigDecimal unitPrice;
  private BigDecimal totalPrice;
}