package com.example.projectservice.client;
 
import java.util.List;
 
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
 
import com.example.projectservice.dto.IssueSummaryResponse;
 
 
@FeignClient(name = "issue-service", url = "${issue-service.url:http://localhost:8083}")
public interface IssueClient {
 
@GetMapping("/api/issues/project/{projectId}")
List<IssueSummaryResponse> getIssuesByProjectId(@PathVariable Long projectId);
}