package com.naveen.ecommerce_backend.entity;

/**
 * OrderStatus represents the lifecycle of an order.
 * Using enum ensures type safety and prevents invalid states.
 */
public enum OrderStatus {

    // Order created successfully
    PLACED,

    // Seller confirmed order
    CONFIRMED,

    // Order shipped to customer
    SHIPPED,

    // Delivered successfully
    DELIVERED,

    // Cancelled before completion
    CANCELLED,

    // Payment or processing failed
    FAILED,

    // Returned after delivery
    RETURNED
}