package com.its.projectservice.dto;

import java.time.LocalDate;

import com.its.projectservice.entity.Project;

public class ProjectResponse {
	private Long projectId;
	private String projectName;
	private Long projectOwner;
	private LocalDate startDate;
	private LocalDate endDate;
	
	
	public ProjectResponse() {
		
	}


	public ProjectResponse(Long projectId, String projectName, Long projectOwner, LocalDate startDate,
			LocalDate endDate) {
		super();
		this.projectId = projectId;
		this.projectName = projectName;
		this.projectOwner = projectOwner;
		this.startDate = startDate;
		this.endDate = endDate;
	}
	
	public static ProjectResponse fromEntity(Project project) {
		return new ProjectResponse(
				project.getProjectId(),
				project.getProjectName(),
				project.getProjectOwner(),
				project.getStartDate(),
				project.getEndDate()
				);
	}


	public Long getProjectId() {
		return projectId;
	}


	public String getProjectName() {
		return projectName;
	}


	public Long getProjectOwner() {
		return projectOwner;
	}


	public LocalDate getStartDate() {
		return startDate;
	}


	public LocalDate getEndDate() {
		return endDate;
	}
	
}
