package com.example.coffeeordersystem.dto.response;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class ToppingResponse {
  private Long id;
  private String name;
  private BigDecimal price;
  private Boolean isAvailable;
}