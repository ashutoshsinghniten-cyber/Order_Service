package com.demo.order.model;

import java.util.List;

// MODEL - CONSUMER copy of user-service's contract (intentionally NOT shared).
public record UserDto(Long id, String firstName, String lastName, String emailAddress, String phone, AddressDto address, PreferencesDto preferences, UserStatus status, UserRole role, List<String> permissions, long createdAt, long updatedAt) {}
