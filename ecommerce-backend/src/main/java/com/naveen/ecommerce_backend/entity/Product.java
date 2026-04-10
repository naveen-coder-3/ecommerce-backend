package com.naveen.ecommerce_backend.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "products")
@Getter
@Setter
@NoArgsConstructor
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150)
    private String name;

    @Column(length = 1000)
    private String description;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal price;

    @Column(nullable = false)
    private Integer stock;

    @Column(nullable = false, length = 80)
    private String category;

    @Column(nullable = false)
    private Boolean active = true;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    @Column(nullable = false)
    private LocalDateTime updatedAt = LocalDateTime.now();
}
package com.naveen.ecommerce_backend.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Product entity represents sellable items in our system.
 *
 * Why separate Product table?
 * - Product data is reused everywhere (catalog, cart, order).
 * - If one product is bought by 100 users, product details still stay in one place.
 */
@Entity
@Table(name = "products")
@Getter
@Setter
@NoArgsConstructor
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    // Auto-generated primary key.
    private Long id;

    @Column(nullable = false, length = 150)
    // Product display name shown in APIs/UI.
    private String name;

    @Column(length = 1000)
    // Optional long description for details page.
    private String description;

    @Column(nullable = false, precision = 12, scale = 2)
    // Using BigDecimal for money to avoid floating-point errors.
    private BigDecimal price;

    @Column(nullable = false)
    // Available stock count for inventory checks.
    private Integer stock;

    @Column(nullable = false, length = 80)
    // Basic category (example: Electronics, Fashion, Books).
    private String category;

    @Column(nullable = false)
    // Soft visibility control: true = active in catalog.
    private Boolean active = true;

    @Column(nullable = false, updatable = false)
    // Creation timestamp for auditing and sorting.
    private LocalDateTime createdAt = LocalDateTime.now();

    @Column(nullable = false)
    // Update timestamp can be changed whenever product is edited.
    private LocalDateTime updatedAt = LocalDateTime.now();
}