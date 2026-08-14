package com.its.issueservice.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.its.issueservice.dto.ProjectResponse;

@FeignClient(name="project-service")
public interface ProjectClient {
	
	@GetMapping("/api/projects/{projectId}") 
	ProjectResponse getProjectById(@PathVariable("projectId") Long projectId);
}
