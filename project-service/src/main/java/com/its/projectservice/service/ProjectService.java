package com.its.projectservice.service;

import java.util.List;

import com.its.projectservice.dto.IssueResponse;
import com.its.projectservice.dto.ProjectRequest;
import com.its.projectservice.dto.ProjectResponse;

public interface ProjectService {
	ProjectResponse createProject(ProjectRequest request);
	
	List<ProjectResponse> getAllProjects();
	
	ProjectResponse getProjectById(Long projectId);
	
	ProjectResponse updateProject(Long projectId,ProjectRequest request);
	
	void deleteProject(Long projectId);
	
	List<ProjectResponse> getProjectsByOwner(Long ownerId);
	
	List<IssueResponse> getIssueByProject(Long projectId);
	
	List<IssueResponse> getIssuesByProjectName(String projectName);
	
	
}
