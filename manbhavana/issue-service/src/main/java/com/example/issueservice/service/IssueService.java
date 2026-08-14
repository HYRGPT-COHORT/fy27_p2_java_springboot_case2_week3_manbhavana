
package com.example.issueservice.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.issueservice.client.ProjectClient;
import com.example.issueservice.dto.IssueRequest;
import com.example.issueservice.dto.IssueResponse;
import com.example.issueservice.dto.ProjectResponse;
import com.example.issueservice.entity.Issue;
import com.example.issueservice.exception.IssueNotFoundException;
import com.example.issueservice.repository.IssueRepository;

@Service
@Transactional
public class IssueService {

    private final IssueRepository issueRepository;
    private final ProjectClient projectClient;

    public IssueService(IssueRepository issueRepository, ProjectClient projectClient) {
        this.issueRepository = issueRepository;
        this.projectClient = projectClient;
    }

    @Transactional(readOnly = true)
    public List<IssueResponse> getAllIssues() {
        return issueRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public IssueResponse createIssue(IssueRequest request) {
        LocalDate today = LocalDate.now();

        Issue issue = new Issue();
        issue.setSummary(request.summary());
        issue.setDescription(request.description());
        issue.setPriority(request.priority());
        issue.setStatus(request.status());
        issue.setProjectId(request.projectId());
        issue.setAssigneeId(request.assigneeId());
        issue.setCreatedById(request.createdById());
        issue.setCreatedOn(today);
        issue.setLastUpdated(today);
        issue.setSprint(request.sprint());
        issue.setStoryPoint(request.storyPoint());
        issue.setTags(request.tags());
        issue.setType(request.type());

        return toResponse(issueRepository.save(issue));
    }

    @Transactional(readOnly = true)
    public IssueResponse getIssueById(Long id) {
        Issue issue = issueRepository.findById(id)
                .orElseThrow(() -> new IssueNotFoundException("Issue with ID " + id + " not found"));
        return toResponse(issue);
    }

    public IssueResponse updateIssue(Long id, IssueRequest request) {
        Issue issue = issueRepository.findById(id)
                .orElseThrow(() -> new IssueNotFoundException("Issue with ID " + id + " not found"));

        issue.setSummary(request.summary());
        issue.setDescription(request.description());
        issue.setPriority(request.priority());
        issue.setStatus(request.status());
        issue.setProjectId(request.projectId());
        issue.setAssigneeId(request.assigneeId());
        issue.setCreatedById(request.createdById());
        issue.setLastUpdated(LocalDate.now());
        issue.setSprint(request.sprint());
        issue.setStoryPoint(request.storyPoint());
        issue.setTags(request.tags());
        issue.setType(request.type());

        return toResponse(issueRepository.save(issue));
    }

    @Transactional(readOnly = true)
    public List<IssueResponse> getIssuesByProjectId(Long projectId) {
        return issueRepository.findByProjectId(projectId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<IssueResponse> getIssuesByAssigneeId(Long assigneeId) {
        return issueRepository.findByAssigneeId(assigneeId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<IssueResponse> getIssuesByOwnerId(Long ownerId) {
        List<ProjectResponse> projects = projectClient.getProjectsByOwnerId(ownerId);

        List<Long> projectIds = projects.stream()
                .map(ProjectResponse::id)
                .toList();

        if (projectIds.isEmpty()) {
            return List.of();
        }

        return issueRepository.findByProjectIdIn(projectIds)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    private IssueResponse toResponse(Issue issue) {
        return new IssueResponse(
                issue.getId(),
                issue.getSummary(),
                issue.getDescription(),
                issue.getPriority(),
                issue.getStatus(),
                issue.getProjectId(),
                issue.getAssigneeId(),
                issue.getCreatedById(),
                issue.getCreatedOn(),
                issue.getLastUpdated(),
                issue.getSprint(),
                issue.getStoryPoint(),
                issue.getTags(),
                issue.getType());
    }
}
