package com.demo.order.model;

public record ApiResponse<T>(T data, String status, String message, long timestamp, int totalCount) {}
