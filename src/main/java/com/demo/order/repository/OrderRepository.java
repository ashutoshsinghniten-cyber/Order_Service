package com.demo.order.repository;

import com.demo.order.model.OrderDto;
import com.demo.order.model.OrderItemDto;
import com.demo.order.model.OrderStatus;
import com.demo.order.model.PaymentMethod;
import com.demo.order.model.ShippingAddressDto;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

// R of data layer: in-memory data (replace with a real DB later)
@Repository
public class OrderRepository {

    private final List<OrderDto> data = List.of(
            new OrderDto(
                    100L, 1L,
                    List.of(new OrderItemDto(500L, "Laptop", 2, 55000.0)),
                    OrderStatus.PENDING, PaymentMethod.UPI,
                    new ShippingAddressDto("Amit Kumar", "12 MG Road", "Mumbai", "Maharashtra", "400001", "+91-9876543210"),
                    110000.0, "INR", 1700000000000L, 1700000001000L, "Please deliver fast"),
            new OrderDto(
                    101L, 2L,
                    List.of(new OrderItemDto(501L, "Phone", 1, 20000.0),
                            new OrderItemDto(502L, "Cover", 1, 500.0)),
                    OrderStatus.SHIPPED, PaymentMethod.CREDIT_CARD,
                    new ShippingAddressDto("Priya Sharma", "45 Park Street", "Delhi", "Delhi", "110001", "+91-9123456789"),
                    20500.0, "INR", 1700000002000L, 1700000003000L, null));

    public List<OrderDto> findAll() {
        return data;
    }

    public Optional<OrderDto> findById(Long id) {
        return data.stream().filter(i -> i.id().equals(id)).findFirst();
    }
}
