package com.example.coffeeordersystem.repository;

import com.example.coffeeordersystem.entity.Order;
import com.example.coffeeordersystem.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
  Page<Order> findByCustomer(User customer, Pageable pageable);
  List<Order> findByOrderStatus(Order.OrderStatus status);

  @Query("SELECT o FROM Order o WHERE o.createdAt BETWEEN :start AND :end")
  List<Order> findByDateRange(LocalDateTime start, LocalDateTime end);
}