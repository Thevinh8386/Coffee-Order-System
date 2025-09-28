package com.example.coffeeordersystem.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReportResponse {
  private String title;
  private Integer totalOrders;
  private BigDecimal totalRevenue;
  private BigDecimal averageOrderValue;
}