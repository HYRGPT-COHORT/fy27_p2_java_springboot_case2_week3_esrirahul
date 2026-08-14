package com.its.projectservice.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="projects")
public class Project {
	
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "project_id")
    private Long projectId;
    
    @Column(name="project_name",nullable=false,length=255)
    private String projectName;
    
    @Column(name="project_owner",nullable=false)
    private Long projectOwner;
    
    @Column(name="start_date",nullable=false)
    private LocalDate startDate;
    
    @Column(name="end_date",nullable=false)
    private LocalDate endDate;
    
    
    public Project() {
    	
    }


	public Project(Long projectId, String projectName, Long projectOwner, LocalDate startDate, LocalDate endDate) {
		super();
		this.projectId = projectId;
		this.projectName = projectName;
		this.projectOwner = projectOwner;
		this.startDate = startDate;
		this.endDate = endDate;
	}


	public Long getProjectId() {
		return projectId;
	}


	public void setProjectId(Long projectId) {
		this.projectId = projectId;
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
