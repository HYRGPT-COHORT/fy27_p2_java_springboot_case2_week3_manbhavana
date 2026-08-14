//
//package com.example.projectservice.service;
//
//import java.util.List;
//
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
//
//import com.example.projectservice.client.IssueClient;
//import com.example.projectservice.dto.IssueSummaryResponse;
//import com.example.projectservice.dto.ProjectRequest;
//import com.example.projectservice.dto.ProjectResponse;
//import com.example.projectservice.entity.Project;
//import com.example.projectservice.exception.DuplicateProjectException;
//import com.example.projectservice.exception.ProjectNotFoundException;
//import com.example.projectservice.repository.ProjectRepository;
//
//@Service
//@Transactional
//public class ProjectService {
//
//    private final ProjectRepository projectRepository;
//    private final IssueClient issueClient;
//
//    public ProjectService(ProjectRepository projectRepository, IssueClient issueClient) {
//        this.projectRepository = projectRepository;
//        this.issueClient = issueClient;
//    }
//
//    @Transactional(readOnly = true)
//    public List<ProjectResponse> getAllProjects() {
//        return projectRepository.findAll()
//                .stream()
//                .map(this::toResponse)
//                .toList();
//    }
//
//    public ProjectResponse createProject(ProjectRequest request) {
//        if (projectRepository.existsByProjectNameIgnoreCase(request.projectName())) {
//            throw new DuplicateProjectException("Project with name " + request.projectName() + " already exists");
//        }
//
//        if (request.endDate().isBefore(request.startDate())) {
//            throw new IllegalArgumentException("End date cannot be before start date");
//        }
//
//        Project project = new Project();
//        project.setProjectName(request.projectName());
//        project.setProjectOwnerId(request.projectOwnerId());
//        project.setStartDate(request.startDate());
//        project.setEndDate(request.endDate());
//
//        return toResponse(projectRepository.save(project));
//    }
//
//    @Transactional(readOnly = true)
//    public ProjectResponse getProjectById(Long projectId) {
//        Project project = projectRepository.findById(projectId)
//                .orElseThrow(() -> new ProjectNotFoundException("Project with ID " + projectId + " not found"));
//        return toResponse(project);
//    }
//
//    public ProjectResponse updateProject(Long projectId, ProjectRequest request) {
//        Project existing = projectRepository.findById(projectId)
//                .orElseThrow(() -> new ProjectNotFoundException("Project with ID " + projectId + " not found"));
//
//        existing.setProjectName(request.projectName());
//        existing.setProjectOwnerId(request.projectOwnerId());
//        existing.setStartDate(request.startDate());
//        existing.setEndDate(request.endDate());
//
//        return toResponse(projectRepository.save(existing));
//    }
//
//    public void deleteProject(Long projectId) {
//        Project existing = projectRepository.findById(projectId)
//                .orElseThrow(() -> new ProjectNotFoundException("Project with ID " + projectId + " not found"));
//        projectRepository.delete(existing);
//    }
//
//    @Transactional(readOnly = true)
//    public List<ProjectResponse> getProjectsByOwnerId(Long ownerId) {
//        return projectRepository.findByProjectOwnerId(ownerId)
//                .stream()
//                .map(this::toResponse)
//                .toList();
//    }
//
//    @Transactional(readOnly = true)
//    public List<IssueSummaryResponse> getIssuesByProjectId(Long projectId) {
//        projectRepository.findById(projectId)
//                .orElseThrow(() -> new ProjectNotFoundException("Project with ID " + projectId + " not found"));
//        return issueClient.getIssuesByProjectId(projectId);
//    }
//
//    @Transactional(readOnly = true)
//    public List<IssueSummaryResponse> getIssuesByProjectName(String projectName) {
//        projectRepository.findByProjectNameIgnoreCase(projectName)
//                .orElseThrow(() -> new ProjectNotFoundException("Project with name " + projectName + " not found"));
//        return issueClient.getIssuesByProjectName(projectName);
//    }
//
//    private ProjectResponse toResponse(Project project) {
//        return new ProjectResponse(
//                project.getId(),
//                project.getProjectName(),
//                project.getStartDate(),
//                project.getEndDate(),
//                project.getProjectOwnerId());
//    }
//}

package com.example.projectservice.service;
 
import java.util.List;
 
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
 
import com.example.projectservice.client.IssueClient;
import com.example.projectservice.dto.IssueSummaryResponse;
import com.example.projectservice.dto.ProjectRequest;
import com.example.projectservice.dto.ProjectResponse;
import com.example.projectservice.entity.Project;
import com.example.projectservice.exception.DuplicateProjectException;
import com.example.projectservice.exception.ProjectNotFoundException;
import com.example.projectservice.repository.ProjectRepository;
 
@Service
@Transactional
public class ProjectService {
 
    private final ProjectRepository projectRepository;
    private final IssueClient issueClient;
 
    public ProjectService(ProjectRepository projectRepository, IssueClient issueClient) {
        this.projectRepository = projectRepository;
        this.issueClient = issueClient;
    }
 
    @Transactional(readOnly = true)
    public List<ProjectResponse> getAllProjects() {
        return projectRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }
 
    public ProjectResponse createProject(ProjectRequest request) {
        if (projectRepository.existsByProjectNameIgnoreCase(request.projectName())) {
            throw new DuplicateProjectException("Project with name " + request.projectName() + " already exists");
        }
 
        if (request.endDate().isBefore(request.startDate())) {
            throw new IllegalArgumentException("End date cannot be before start date");
        }
 
        Project project = new Project();
        project.setProjectName(request.projectName());
        project.setProjectOwnerId(request.projectOwnerId());
        project.setStartDate(request.startDate());
        project.setEndDate(request.endDate());
 
        return toResponse(projectRepository.save(project));
    }
 
    @Transactional(readOnly = true)
    public ProjectResponse getProjectById(Long projectId) {
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new ProjectNotFoundException("Project with ID " + projectId + " not found"));
        return toResponse(project);
    }
 
    public ProjectResponse updateProject(Long projectId, ProjectRequest request) {
        Project existing = projectRepository.findById(projectId)
                .orElseThrow(() -> new ProjectNotFoundException("Project with ID " + projectId + " not found"));
 
        existing.setProjectName(request.projectName());
        existing.setProjectOwnerId(request.projectOwnerId());
        existing.setStartDate(request.startDate());
        existing.setEndDate(request.endDate());
 
        return toResponse(projectRepository.save(existing));
    }
 
    public void deleteProject(Long projectId) {
        Project existing = projectRepository.findById(projectId)
                .orElseThrow(() -> new ProjectNotFoundException("Project with ID " + projectId + " not found"));
        projectRepository.delete(existing);
    }
 
    @Transactional(readOnly = true)
    public List<ProjectResponse> getProjectsByOwnerId(Long ownerId) {
        return projectRepository.findByProjectOwnerId(ownerId)
                .stream()
                .map(this::toResponse)
                .toList();
    }
 
    @Transactional(readOnly = true)
    public List<IssueSummaryResponse> getIssuesByProjectId(Long projectId) {
        projectRepository.findById(projectId)
                .orElseThrow(() -> new ProjectNotFoundException("Project with ID " + projectId + " not found"));
        return issueClient.getIssuesByProjectId(projectId);
    }
 
 
    @Transactional(readOnly = true)
    public List<IssueSummaryResponse> getIssuesByProjectName(String projectName) {
 
        Project project = projectRepository.findByProjectNameIgnoreCase(projectName)
                .orElseThrow(() -> new ProjectNotFoundException(
                        "Project with name " + projectName + " not found"));
 
        return issueClient.getIssuesByProjectId(project.getId()); // ← Use ID instead!
    }
 
 
    private ProjectResponse toResponse(Project project) {
        return new ProjectResponse(
                project.getId(),
                project.getProjectName(),
                project.getStartDate(),
                project.getEndDate(),
                project.getProjectOwnerId());
    }
}
