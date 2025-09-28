package com.example.coffeeordersystem.repository;

import com.example.coffeeordersystem.entity.Drink;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DrinkRepository extends JpaRepository<Drink, Long> {
  Page<Drink> findByIsAvailableTrue(Pageable pageable);
  List<Drink> findByCategoryIdAndIsAvailableTrue(Long categoryId);

  @Query("SELECT d FROM Drink d WHERE d.name LIKE %:keyword% AND d.isAvailable = true")
  Page<Drink> searchByName(String keyword, Pageable pageable);
}