package com.naveen.ecommerce_backend.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

/**
 * OrderItem = one line item inside an order.
 */
@Entity
@Table(name = "order_items")
@Getter
@Setter
@NoArgsConstructor
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "order_id", nullable = false)
    private Order order;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    @Column(nullable = false)
    private Integer quantity;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal priceAtPurchase;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal lineTotal;

    /**
     * Automatically calculate line total before saving/updating
     */
    @PrePersist
    @PreUpdate
    public void calculateLineTotal() {
        if (priceAtPurchase != null && quantity != null) {
            this.lineTotal = priceAtPurchase.multiply(BigDecimal.valueOf(quantity));
        }
    }
}