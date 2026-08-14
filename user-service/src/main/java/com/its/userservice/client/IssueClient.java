package com.its.userservice.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.its.userservice.dto.IssueResponse;

@FeignClient(name="issue-service")
public interface IssueClient {
	@GetMapping("/api/issues/assignee/{assigneeId}")
	List<IssueResponse> getIssuesByAssignee(@PathVariable("assigneeId") Long assigneeId );
}
