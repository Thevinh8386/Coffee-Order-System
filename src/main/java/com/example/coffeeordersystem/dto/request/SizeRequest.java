package com.example.coffeeordersystem.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class SizeRequest {
  @NotNull
  private String sizeName; // S, M, L

  private BigDecimal priceAdjustment = BigDecimal.ZERO;
  private Boolean isAvailable = true;
}