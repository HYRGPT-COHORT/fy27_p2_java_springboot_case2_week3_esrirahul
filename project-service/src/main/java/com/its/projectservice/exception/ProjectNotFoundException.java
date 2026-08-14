package com.its.projectservice.exception;

public class ProjectNotFoundException extends RuntimeException{
	public ProjectNotFoundException(Long projectId) {
		super("Project not found with project id :"+projectId);
	}
}
