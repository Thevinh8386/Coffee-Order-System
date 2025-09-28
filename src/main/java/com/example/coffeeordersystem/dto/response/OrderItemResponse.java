package com.example.coffeeordersystem.dto.response;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class OrderItemResponse {
  private Long id;
  private String drinkName;
  private String size;
  private Integer quantity;
  private BigDecimal unitPrice;
  private BigDecimal totalPrice;
  private String note;
  private List<OrderToppingResponse> toppings;
}