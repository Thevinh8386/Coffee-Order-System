package com.example.coffeeordersystem.dto.response;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class DrinkResponse {
  private Long id;
  private String name;
  private String description;
  private String image;
  private BigDecimal basePrice;
  private Boolean isAvailable;
  private Double rating;
  private Integer totalReviews;
  private String categoryName;
  private List<SizeResponse> sizes;
  private List<ToppingResponse> availableToppings;
}