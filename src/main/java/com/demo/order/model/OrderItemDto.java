package com.demo.order.model;

public record OrderItemDto(Long itemId, String itemName, int quantity, double unitPrice) {}
