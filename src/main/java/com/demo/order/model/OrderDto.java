package com.demo.order.model;

import java.util.List;

// MODEL - PROVIDER contract (this service owns it). Changing it breaks the other two services.
// BREAKING CHANGES (Level 8 - Full Overhaul):
//   1.  customerId renamed to buyerId
//   2.  itemId + quantity removed → replaced with List<OrderItemDto> items
//   3.  String status → OrderStatus enum
//   4.  paymentMethod added as PaymentMethod enum
//   5.  shippingAddress added as nested ShippingAddressDto
//   6.  totalAmount added as double
//   7.  currency added as String
//   8.  String createdAt → long placedAt
//   9.  updatedAt added as long
//   10. notes added as String
public record OrderDto(
        Long id,
        Long buyerId,
        List<OrderItemDto> items,
        OrderStatus status,
        PaymentMethod paymentMethod,
        ShippingAddressDto shippingAddress,
        double totalAmount,
        String currency,
        long placedAt,
        long updatedAt,
        String notes
) {}
