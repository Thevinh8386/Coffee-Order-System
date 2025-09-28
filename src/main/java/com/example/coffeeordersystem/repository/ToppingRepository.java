package com.example.coffeeordersystem.repository;

import com.example.coffeeordersystem.entity.Topping;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ToppingRepository extends JpaRepository<Topping, Long> {
  List<Topping> findByIsAvailableTrue();
}