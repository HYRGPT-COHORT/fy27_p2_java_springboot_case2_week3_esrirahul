package com.its.projectservice.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.its.projectservice.client.IssueClient;
import com.its.projectservice.client.UserClient;
import com.its.projectservice.dto.IssueResponse;
import com.its.projectservice.dto.ProjectRequest;
import com.its.projectservice.dto.ProjectResponse;
import com.its.projectservice.entity.Project;
import com.its.projectservice.exception.ProjectNotFoundException;
import com.its.projectservice.exception.ResourceNotFoundException;
import com.its.projectservice.repository.ProjectRepository;

import feign.FeignException;
 
@Service
@Transactional
public class ProjectServiceImpl implements ProjectService{
	
	private final ProjectRepository projectRepository;
	private final UserClient userClient;
	private final IssueClient issueCLient;
	public ProjectServiceImpl(ProjectRepository projectRepository,UserClient userClient,IssueClient issueClient) {
		this.projectRepository=projectRepository;
		this.userClient=userClient;
		this.issueCLient=issueClient;
	}
	
	

	@Override
	public ProjectResponse createProject(ProjectRequest request) {
		//checking weather the owner exists in the user_db using feign client
		try {
		userClient.getUserById(request.getProjectOwner());
		}catch(FeignException.NotFound ex){
			throw new ResourceNotFoundException("user not found with ProjectOwnerId :"+request.getProjectName());
		}
		
		Project project =new Project();
		
		project.setProjectName(request.getProjectName());
		project.setProjectOwner(request.getProjectOwner());
		project.setStartDate(request.getStartDate());
		project.setEndDate(request.getEndDate());
		
		Project savedProject=projectRepository.save(project);
		
		
		return ProjectResponse.fromEntity(savedProject);
	}

	@Override
	@Transactional(readOnly=true)
	public List<ProjectResponse> getAllProjects() {
		
		 return projectRepository.findAll()
                .stream()
                .map(ProjectResponse::fromEntity)
                .toList();
	}

	@Override
	@Transactional(readOnly=true)
	public ProjectResponse getProjectById(Long projectId) {
		Project project=projectRepository.findById(projectId).
				orElseThrow(()-> new ProjectNotFoundException(projectId));
		
		return ProjectResponse.fromEntity(project);
	}

	@Override
	public ProjectResponse updateProject(Long projectId, ProjectRequest request) {
		Project project = projectRepository.findById(projectId).orElseThrow(()->
			new ProjectNotFoundException(projectId)
		);
		
		//verifying weather the user exists or not in user_db using feign client
		try {
		userClient.getUserById(request.getProjectOwner());
		}catch(FeignException.NotFound ex) {
			throw new ResourceNotFoundException("user not found with Project Owner id :"+request.getProjectName());
			
		}
		
		
		project.setProjectName(request.getProjectName());
		project.setProjectOwner(request.getProjectOwner());
		project.setStartDate(request.getStartDate());
		project.setEndDate(request.getEndDate());
		
		Project updatedProject=projectRepository.save(project);
		
		
		
		return ProjectResponse.fromEntity(updatedProject);
	}

	@Override
	public void deleteProject(Long projectId) {
		Project project= projectRepository.findById(projectId).orElseThrow(()->
			new ProjectNotFoundException(projectId)
		);
		
		projectRepository.delete(project);
		
	}

	@Override
	@Transactional(readOnly=true)
	public List<ProjectResponse> getProjectsByOwner(Long ownerId) {
		
		try {
		userClient.getUserById(ownerId);
		}catch(FeignException.NotFound ex) {
			throw new ResourceNotFoundException("user not found with Project Owner id :"+ownerId);
			
		}		
		return projectRepository.findByProjectOwner(ownerId).stream()
				.map(ProjectResponse::fromEntity)
				.toList();
	}



	@Override
	@Transactional(readOnly=true)
	public List<IssueResponse> getIssueByProject(Long projectId) {
		//verifying project exists or not
		projectRepository.findById(projectId).orElseThrow(
				()-> new ProjectNotFoundException(projectId)
				);
		return  issueCLient.getIssuesByProject(projectId);
	}



	@Override
	@Transactional(readOnly=true)
	public List<IssueResponse> getIssuesByProjectName(String projectName) {
		Project project=projectRepository.findByProjectName(projectName).orElseThrow(()->
		new RuntimeException("project not found with :"+projectName)
		);
		
		return  issueCLient.getIssuesByProject(project.getProjectId());
	}
	
}
