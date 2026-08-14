package com.its.projectservice.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.its.projectservice.dto.IssueResponse;

@FeignClient(name="issue-service")
public interface IssueClient {
	@GetMapping("/api/issues/project/{projectId}")
	List<IssueResponse> getIssuesByProject(@PathVariable("projectId") Long projectId);
}
