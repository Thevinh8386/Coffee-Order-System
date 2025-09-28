package com.example.coffeeordersystem.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class PromotionRequest {
  @NotBlank
  private String name;

  private String description;

  @NotNull
  private String promotionType; // PERCENTAGE or FIXED_AMOUNT

  @NotNull
  @DecimalMin("0.0")
  private BigDecimal discountValue;

  private BigDecimal minOrderAmount;
  private BigDecimal maxDiscount;
  private Integer usageLimit;

  @NotNull
  private LocalDate startDate;

  @NotNull
  private LocalDate endDate;

  private Boolean isActive = true;
}