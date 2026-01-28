package com.delivery.confirmation.repository;
import com.delivery.confirmation.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
public interface OrderRepository extends JpaRepository<Order, Long> {}