package com.stitchcraft.studio.repository;

import com.stitchcraft.studio.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findByStatus(String status);

    List<Order> findByCustomerId(Long customerId);

    List<Order> findByProductType(String productType);

    @Query("SELECT o FROM Order o WHERE o.dueDate BETWEEN :startDate AND :endDate")
    List<Order> findByDueDateBetween(LocalDate startDate, LocalDate endDate);

    @Query("SELECT o FROM Order o WHERE o.orderDate BETWEEN :startDate AND :endDate")
    List<Order> findByOrderDateBetween(LocalDate startDate, LocalDate endDate);
}
