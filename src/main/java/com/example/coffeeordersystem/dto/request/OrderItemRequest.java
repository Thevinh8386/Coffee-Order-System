package com.example.coffeeordersystem.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Data
public class OrderItemRequest {
  @NotNull
  private Long drinkId;

  @NotNull
  private String size;

  @NotNull
  @Min(1)
  private Integer quantity;

  private String note;
  private List<ToppingRequest> toppings;
}
