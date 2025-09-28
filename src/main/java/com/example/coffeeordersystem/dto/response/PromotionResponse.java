package com.example.coffeeordersystem.dto.response;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class PromotionResponse {
  private Long id;
  private String name;
  private String description;
  private String promotionType;
  private BigDecimal discountValue;
  private BigDecimal minOrderAmount;
  private BigDecimal maxDiscount;
  private Integer usageLimit;
  private Integer usedCount;
  private LocalDate startDate;
  private LocalDate endDate;
  private Boolean isActive;
  private LocalDateTime createdAt;
}
