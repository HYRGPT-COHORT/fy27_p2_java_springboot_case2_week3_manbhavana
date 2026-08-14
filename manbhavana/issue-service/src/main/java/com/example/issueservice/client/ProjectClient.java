
package com.example.issueservice.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.issueservice.dto.ProjectResponse;

@FeignClient(name = "project-service", url = "${project-service.url:http://localhost:8082}")
public interface ProjectClient {

    @GetMapping("/api/projects/owner/{ownerId}")
    List<ProjectResponse> getProjectsByOwnerId(@PathVariable Long ownerId);
}
