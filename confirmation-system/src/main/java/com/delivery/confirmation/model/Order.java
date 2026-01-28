package com.delivery.confirmation.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "orders")
@Data
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "customer_name") // Matches your MySQL column name
    private String customerName;
    
    private String status;
    private Double totalAmount;
}