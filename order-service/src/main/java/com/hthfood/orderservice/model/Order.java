package com.hthfood.orderservice.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "orders")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "customerId khong duoc de trong")
    @Column(nullable = false)
    private Long customerId;

    @NotNull(message = "productId khong duoc de trong")
    @Column(nullable = false)
    private Long productId;

    @NotNull(message = "So luong khong duoc de trong")
    @Min(value = 1, message = "So luong toi thieu la 1")
    @Column(nullable = false)
    private Integer quantity;

    @NotNull(message = "Tong tien khong duoc de trong")
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal totalPrice;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OrderStatus status = OrderStatus.PENDING;

    @Column(updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();
}
