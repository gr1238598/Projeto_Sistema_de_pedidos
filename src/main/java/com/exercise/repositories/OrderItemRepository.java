package com.exercise.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.exercise.entities.OrderItem;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long>{

}
