
package com.example.userservice.dto;

import com.example.userservice.entity.UserRole;

public record UserResponse(
        Long userId,
        String name,
        String email,
        String profile,
        UserRole role
) {
}
