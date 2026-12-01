package com.demo.order.model;

public record ShippingAddressDto(String fullName, String street, String city, String state, String pincode, String phone) {}
