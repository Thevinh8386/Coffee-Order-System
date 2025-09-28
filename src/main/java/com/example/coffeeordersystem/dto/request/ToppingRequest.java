package com.example.coffeeordersystem.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ToppingRequest {
  @NotNull
  private Long toppingId;

  @NotNull
  @Min(1)
  private Integer quantity;
}