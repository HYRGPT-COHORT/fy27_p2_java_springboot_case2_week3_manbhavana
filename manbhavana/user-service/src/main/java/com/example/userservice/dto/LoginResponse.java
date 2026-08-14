
package com.example.userservice.dto;

public record LoginResponse(
        String message,
        UserResponse user
) {
}
