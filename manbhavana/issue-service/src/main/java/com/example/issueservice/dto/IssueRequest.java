
package com.example.issueservice.dto;

import com.example.issueservice.entity.IssueStatus;
import com.example.issueservice.entity.IssueType;
import com.example.issueservice.entity.Priority;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record IssueRequest(
        @NotBlank(message = "Summary is required")
        String summary,

        @NotBlank(message = "Description is required")
        String description,

        @NotNull(message = "Priority is required")
        Priority priority,

        @NotNull(message = "Status is required")
        IssueStatus status,

        @NotNull(message = "Project id is required")
        Long projectId,

        @NotNull(message = "Assignee id is required")
        Long assigneeId,

        @NotNull(message = "Created by id is required")
        Long createdById,

        String sprint,

        Integer storyPoint,

        String tags,

        @NotNull(message = "Type is required")
        IssueType type
) {
}
