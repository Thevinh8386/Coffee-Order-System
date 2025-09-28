package com.example.coffeeordersystem.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class DrinkRequest {
  @NotBlank
  private String name;

  private String description;
  private String image;

  @NotNull
  @DecimalMin("0.0")
  private BigDecimal basePrice;

  @NotNull
  private Long categoryId;

  private Boolean isAvailable = true;

  private List<SizeRequest> sizes;
  private List<Long> availableToppingIds;
}