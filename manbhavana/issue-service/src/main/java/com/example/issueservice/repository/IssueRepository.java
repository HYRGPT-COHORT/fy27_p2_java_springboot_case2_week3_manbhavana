
package com.example.issueservice.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.issueservice.entity.Issue;

public interface IssueRepository extends JpaRepository<Issue, Long> {

    List<Issue> findByProjectId(Long projectId);

    List<Issue> findByAssigneeId(Long assigneeId);

    List<Issue> findByProjectIdIn(List<Long> projectIds);
}
