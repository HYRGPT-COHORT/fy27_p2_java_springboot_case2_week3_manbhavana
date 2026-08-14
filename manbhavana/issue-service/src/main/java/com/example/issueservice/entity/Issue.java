
package com.example.issueservice.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "issues")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Issue {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String summary;

    @Column(nullable = false, length = 2000)
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Priority priority;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private IssueStatus status;

    @Column(name = "project", nullable = false)
    private Long projectId;

    @Column(name = "assignee", nullable = false)
    private Long assigneeId;

    @Column(name = "created_by", nullable = false)
    private Long createdById;

    @Column(name = "created_on", nullable = false)
    private LocalDate createdOn;

    @Column(name = "last_updated", nullable = false)
    private LocalDate lastUpdated;

    private String sprint;

    @Column(name = "story_point")
    private Integer storyPoint;

    private String tags;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private IssueType type;
}
