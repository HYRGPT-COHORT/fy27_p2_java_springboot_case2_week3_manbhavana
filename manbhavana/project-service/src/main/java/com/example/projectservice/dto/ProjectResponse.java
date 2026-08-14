
package com.example.projectservice.dto;

import java.time.LocalDate;

public record ProjectResponse(
        Long id,
        String projectName,
        LocalDate startDate,
        LocalDate endDate,
        Long projectOwnerId
) {
}
