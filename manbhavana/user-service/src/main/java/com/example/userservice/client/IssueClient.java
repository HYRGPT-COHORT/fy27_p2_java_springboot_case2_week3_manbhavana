
package com.example.userservice.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.userservice.dto.IssueSummaryResponse;

@FeignClient(
        name = "issue-service",
        url = "${issue-service.url:http://localhost:8083}"
)
public interface IssueClient {

    @GetMapping("/api/issues/assignee/{assigneeId}")
    List<IssueSummaryResponse> getIssuesByAssignee(
            @PathVariable Long assigneeId);
}
