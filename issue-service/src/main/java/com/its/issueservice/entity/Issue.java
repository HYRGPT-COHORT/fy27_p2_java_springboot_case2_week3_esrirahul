package com.its.issueservice.entity;

import com.its.issueservice.enums.IssuePriority;
import com.its.issueservice.enums.IssueStatus;
import com.its.issueservice.enums.IssueType;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "issues")
public class Issue {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 255)
    private String summary;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private IssuePriority priority;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private IssueStatus status;

    @Column(name = "created_on_date", nullable = false)
    private LocalDate createdOnDate;

    @Column(name = "last_updated", nullable = false)
    private LocalDate lastUpdated;

    /*
     * IDs belonging to other microservices.
     *
     * project     -> Project Service
     * assignee    -> User Service
     * createdBy   -> User Service
     */
    @Column(nullable = false)
    private Long project;

    @Column(name = "created_by", nullable = false)
    private Long createdBy;

    @Column(nullable = false)
    private Long assignee;

    @Column(length = 255)
    private String sprint;

    @Column(name = "story_point")
    private Integer storyPoint;

    @Column(length = 1000)
    private String tags;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private IssueType type;

    public Issue() {
    }

    public Issue(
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

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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