package com.its.issueservice.dto;

import com.its.issueservice.entity.Issue;
import com.its.issueservice.enums.IssuePriority;
import com.its.issueservice.enums.IssueStatus;
import com.its.issueservice.enums.IssueType;

import java.time.LocalDate;

public class IssueResponse {

    private Long id;
    private String summary;
    private String description;
    private IssuePriority priority;
    private IssueStatus status;
    private LocalDate createdOnDate;
    private LocalDate lastUpdated;
    private Long project;
    private Long createdBy;
    private Long assignee;
    private String sprint;
    private Integer storyPoint;
    private String tags;
    private IssueType type;

    public IssueResponse() {
    }

    public IssueResponse(
            Long id,
            String summary,
            String description,
            IssuePriority priority,
            IssueStatus status,
            LocalDate createdOnDate,
            LocalDate lastUpdated,
            Long project,
            Long createdBy,
            Long assignee,
            String sprint,
            Integer storyPoint,
            String tags,
            IssueType type) {

        this.id = id;
        this.summary = summary;
        this.description = description;
        this.priority = priority;
        this.status = status;
        this.createdOnDate = createdOnDate;
        this.lastUpdated = lastUpdated;
        this.project = project;
        this.createdBy = createdBy;
        this.assignee = assignee;
        this.sprint = sprint;
        this.storyPoint = storyPoint;
        this.tags = tags;
        this.type = type;
    }

    public static IssueResponse fromEntity(Issue issue) {

        return new IssueResponse(
                issue.getId(),
                issue.getSummary(),
                issue.getDescription(),
                issue.getPriority(),
                issue.getStatus(),
                issue.getCreatedOnDate(),
                issue.getLastUpdated(),
                issue.getProject(),
                issue.getCreatedBy(),
                issue.getAssignee(),
                issue.getSprint(),
                issue.getStoryPoint(),
                issue.getTags(),
                issue.getType()
        );
    }

    public Long getId() {
        return id;
    }

    public String getSummary() {
        return summary;
    }

    public String getDescription() {
        return description;
    }

    public IssuePriority getPriority() {
        return priority;
    }

    public IssueStatus getStatus() {
        return status;
    }

    public LocalDate getCreatedOnDate() {
        return createdOnDate;
    }

    public LocalDate getLastUpdated() {
        return lastUpdated;
    }

    public Long getProject() {
        return project;
    }

    public Long getCreatedBy() {
        return createdBy;
    }

    public Long getAssignee() {
        return assignee;
    }

    public String getSprint() {
        return sprint;
    }

    public Integer getStoryPoint() {
        return storyPoint;
    }

    public String getTags() {
        return tags;
    }

    public IssueType getType() {
        return type;
    }
}