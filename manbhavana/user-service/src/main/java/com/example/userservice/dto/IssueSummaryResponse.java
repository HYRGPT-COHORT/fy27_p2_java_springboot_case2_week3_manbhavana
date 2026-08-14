
package com.example.userservice.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record IssueSummaryResponse(
        Long id,
        String summary,
        String status,
        Long projectId,
        Long assigneeId
) {
}
