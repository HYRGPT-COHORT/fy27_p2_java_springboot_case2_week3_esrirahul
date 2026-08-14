package com.its.issueservice.dto;

import com.its.issueservice.enums.IssuePriority;
import com.its.issueservice.enums.IssueStatus;
import com.its.issueservice.enums.IssueType;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public class IssueRequest {

    @NotBlank(message = "Summary is required")
    @Size(max = 255, message = "Summary cannot exceed 255 characters")
    private String summary;

    @NotBlank(message = "Description is required")
    private String description;

    @NotNull(message = "Priority is required")
    private IssuePriority priority;

    @NotNull(message = "Status is required")
    private IssueStatus status;

    @NotNull(message = "Created date is required")
    private LocalDate createdOnDate;

    @NotNull(message = "Last updated date is required")
    private LocalDate lastUpdated;

    @NotNull(message = "Project ID is required")
    private Long project;

    @NotNull(message = "Created by user ID is required")
    private Long createdBy;

    @NotNull(message = "Assignee ID is required")
    private Long assignee;

    @Size(max = 255, message = "Sprint cannot exceed 255 characters")
    private String sprint;

    @Min(value = 0, message = "Story point cannot be negative")
    private Integer storyPoint;

    @Size(max = 1000, message = "Tags cannot exceed 1000 characters")
    private String tags;

    @NotNull(message = "Issue type is required")
    private IssueType type;

    public IssueRequest() {
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public IssuePriority getPriority() {
        return priority;
    }

    public void setPriority(IssuePriority priority) {
        this.priority = priority;
    }

    public IssueStatus getStatus() {
        return status;
    }

    public void setStatus(IssueStatus status) {
        this.status = status;
    }

    public LocalDate getCreatedOnDate() {
        return createdOnDate;
    }

    public void setCreatedOnDate(LocalDate createdOnDate) {
        this.createdOnDate = createdOnDate;
    }

    public LocalDate getLastUpdated() {
        return lastUpdated;
    }

    public void setLastUpdated(LocalDate lastUpdated) {
        this.lastUpdated = lastUpdated;
    }

    public Long getProject() {
        return project;
    }

    public void setProject(Long project) {
        this.project = project;
    }

    public Long getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(Long createdBy) {
        this.createdBy = createdBy;
    }

    public Long getAssignee() {
        return assignee;
    }

    public void setAssignee(Long assignee) {
        this.assignee = assignee;
    }

    public String getSprint() {
        return sprint;
    }

    public void setSprint(String sprint) {
        this.sprint = sprint;
    }

    public Integer getStoryPoint() {
        return storyPoint;
    }

    public void setStoryPoint(Integer storyPoint) {
        this.storyPoint = storyPoint;
    }

    public String getTags() {
        return tags;
    }

    public void setTags(String tags) {
        this.tags = tags;
    }

    public IssueType getType() {
        return type;
    }

    public void setType(IssueType type) {
        this.type = type;
    }
}