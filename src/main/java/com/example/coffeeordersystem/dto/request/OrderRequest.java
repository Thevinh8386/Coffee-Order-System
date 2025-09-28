package com.example.coffeeordersystem.dto.request;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Data
public class OrderRequest {
  @NotEmpty
  private List<OrderItemRequest> items;

  @NotNull
  private String paymentMethod;

  private String customerNote;
  private String deliveryAddress;
  private Long promotionId;
}