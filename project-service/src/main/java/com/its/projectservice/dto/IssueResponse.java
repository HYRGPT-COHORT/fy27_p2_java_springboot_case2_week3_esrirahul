package com.its.projectservice.dto;

import java.time.LocalDate;

public class IssueResponse {

    private Long id;
    private String summary;
    private String description;
    private String priority;
    private String status;
    private LocalDate createdOnDate;
    private LocalDate lastUpdated;
    private Long project;
    private Long createdBy;
    private Long assignee;
    private String sprint;
    private Integer storyPoint;
    private String tags;
    private String type;

    public IssueResponse() {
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

    public String getPriority() {
        return priority;
    }

    public String getStatus() {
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

    public String getType() {
        return type;
    }
}