package com.its.projectservice.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class ProjectRequest {
	@NotBlank(message="Project name is required")
	@Size(max=255, message="project name should not exceed 255 charecters")
	private String projectName;
	
	@NotNull(message="Project owner is required")
	private Long projectOwner;
	
	@NotNull(message="start date is required")
	private LocalDate startDate;
	
	@NotNull(message="end date is required")
	private LocalDate endDate;
	
	public ProjectRequest() {
		
	}

	public String getProjectName() {
		return projectName;
	}

	public void setProjectName(String projectName) {
		this.projectName = projectName;
	}

	public Long getProjectOwner() {
		return projectOwner;
	}

	public void setProjectOwner(Long projectOwner) {
		this.projectOwner = projectOwner;
	}

	public LocalDate getStartDate() {
		return startDate;
	}

	public void setStartDate(LocalDate startDate) {
		this.startDate = startDate;
	}

	public LocalDate getEndDate() {
		return endDate;
	}

	public void setEndDate(LocalDate endDate) {
		this.endDate = endDate;
	}
	
	
	
	
}
