package com.example.coffeeordersystem.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "drinks")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Drink {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne
  @JoinColumn(name = "category_id")
  private Category category;

  @Column(nullable = false)
  private String name;

  private String description;
  private String image;

  @Column(name = "base_price", nullable = false, precision = 10, scale = 2)
  private BigDecimal basePrice;

  @Column(name = "is_available")
  private Boolean isAvailable = true;

  @Column
  private Double rating = 0.0;

  @Column(name = "total_reviews")
  private Integer totalReviews = 0;

  @Column(name = "created_at")
  private LocalDateTime createdAt;

  @Column(name = "updated_at")
  private LocalDateTime updatedAt;

  @OneToMany(mappedBy = "drink", cascade = CascadeType.ALL)
  private List<DrinkSize> sizes;

  @ManyToMany
  @JoinTable(
      name = "drink_toppings",
      joinColumns = @JoinColumn(name = "drink_id"),
      inverseJoinColumns = @JoinColumn(name = "topping_id")
  )
  private List<Topping> availableToppings;

  @PrePersist
  protected void onCreate() {
    createdAt = LocalDateTime.now();
    updatedAt = LocalDateTime.now();
  }

  @PreUpdate
  protected void onUpdate() {
    updatedAt = LocalDateTime.now();
  }
}