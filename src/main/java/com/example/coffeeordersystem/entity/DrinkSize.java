package com.example.coffeeordersystem.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Table(name = "drink_sizes")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DrinkSize {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne
  @JoinColumn(name = "drink_id", nullable = false)
  private Drink drink;

  @Enumerated(EnumType.STRING)
  @Column(name = "size_name", nullable = false)
  private Size sizeName;

  @Column(name = "price_adjustment", precision = 10, scale = 2)
  private BigDecimal priceAdjustment = BigDecimal.ZERO;

  @Column(name = "is_available")
  private Boolean isAvailable = true;

  public enum Size {
    S, M, L
  }
}