package com.naveen.ecommerce_backend.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String fullName;

    @Column(nullable = false, unique = true, length = 120)
    private String email;

    @Column(nullable = false, length = 255)
    private String password;

    @Column(nullable = false, length = 20)
    private String role = "ROLE_USER";

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Order> orders = new ArrayList<>();
}
package com.naveen.ecommerce_backend.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * User entity represents a customer account in our e-commerce backend.
 *
 * Deep idea:
 * - This table stores identity + login details.
 * - Later, one user can place multiple orders.
 * - So we model OneToMany relation from User -> Order.
 */
@Entity
@Table(name = "users") // "user" can be a reserved word in some DBs, so "users" is safer.
@Getter
@Setter
@NoArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    // Auto-increment primary key managed by MySQL.
    private Long id;

    @Column(nullable = false, length = 100)
    // Full name shown in profile/order history.
    private String fullName;

    @Column(nullable = false, unique = true, length = 120)
    // Unique email is used as login identifier.
    private String email;

    @Column(nullable = false, length = 255)
    // We will store BCrypt hashed password (never plain text).
    private String password;

    @Column(nullable = false, length = 20)
    // Basic role model for now (example: ROLE_USER, ROLE_ADMIN).
    private String role = "ROLE_USER";

    @Column(nullable = false, updatable = false)
    // Captures account creation time once.
    private LocalDateTime createdAt = LocalDateTime.now();

    /**
     * One user can have many orders.
     *
     * mappedBy = "user":
     * - "user" field will be owned in Order entity (we create later).
     * cascade = ALL:
     * - If user persists/updates/deletes, related orders are cascaded.
     * fetch = LAZY:
     * - Orders are loaded only when required (performance friendly).
     */
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Order> orders = new ArrayList<>();
}