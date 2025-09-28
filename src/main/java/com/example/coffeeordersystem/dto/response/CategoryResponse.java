package com.example.coffeeordersystem.dto.response;

import lombok.Data;

@Data
public class CategoryResponse {
  private Long id;
  private String name;
  private String description;
  private String image;
}
