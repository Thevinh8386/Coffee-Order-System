package com.example.coffeeordersystem.dto.response;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class OrderResponse {
  private Long id;
  private String orderCode;
  private BigDecimal totalAmount;
  private BigDecimal discountAmount;
  private BigDecimal finalAmount;
  private String paymentMethod;
  private String paymentStatus;
  private String orderStatus;
  private String customerNote;
  private String deliveryAddress;
  private LocalDateTime createdAt;
  private LocalDateTime updatedAt;
  private List<OrderItemResponse> items;
}