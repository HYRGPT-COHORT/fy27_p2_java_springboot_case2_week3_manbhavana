
package com.example.issueservice.dto;

import java.time.LocalDate;

import com.example.issueservice.entity.IssueStatus;
import com.example.issueservice.entity.IssueType;
import com.example.issueservice.entity.Priority;

public record IssueResponse(
        Long id,
        String summary,
        String description,
        Priority priority,
        IssueStatus status,
        Long projectId,
        Long assigneeId,
        Long createdById,
        LocalDate createdOn,
        LocalDate lastUpdated,
        String sprint,
        Integer storyPoint,
        String tags,
        IssueType type
) {
}
