package com.example.issueservice.dto;

import java.time.LocalDate;

public record ProjectResponse(
        Long id,
        String projectName,
        LocalDate startDate,
        LocalDate endDate,
        Long projectOwnerId
) {
}
