package com.demo.order.model;

// MODEL - CONSUMER copy of user-service's contract (intentionally NOT shared).
public record UserDto(Long id, String name, String email, AddressDto address, List<String> phoneNumbers, List<TagDto> tags) {}
