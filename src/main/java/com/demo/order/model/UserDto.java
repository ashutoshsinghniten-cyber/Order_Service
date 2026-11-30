package com.demo.order.model;

import java.util.List;

// MODEL - CONSUMER copy of user-service's contract (intentionally NOT shared).
public record UserDto(Long id, String name, String email, List<String> badges, List<ProjectDto> projects, UserStatus status) {}
