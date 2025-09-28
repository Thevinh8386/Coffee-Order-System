package com.example.coffeeordersystem.dto.response;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class SizeResponse {
  private String size;
  private BigDecimal priceAdjustment;
  private Boolean isAvailable;
}