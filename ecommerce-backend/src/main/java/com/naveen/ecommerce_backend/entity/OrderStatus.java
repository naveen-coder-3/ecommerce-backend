package com.naveen.ecommerce_backend.entity;

public enum OrderStatus {
    PLACED,
    CONFIRMED,
    SHIPPED,
    DELIVERED,
    CANCELLED
}
package com.naveen.ecommerce_backend.entity;

/**
 * Enum keeps order lifecycle values fixed and type-safe.
 *
 * Why enum?
 * - Prevents random typo strings in DB/API.
 * - Makes interview explanation strong: "domain-safe state model".
 */
public enum OrderStatus {
    PLACED,
    CONFIRMED,
    SHIPPED,
    DELIVERED,
    CANCELLED
}