package com.its.issueservice.service;

import com.its.issueservice.dto.IssueRequest;
import com.its.issueservice.dto.IssueResponse;

import java.util.List;

public interface IssueService {

    IssueResponse createIssue(IssueRequest request);

    IssueResponse getIssueById(Long id);

    List<IssueResponse> getAllIssues();

    IssueResponse updateIssue(Long id, IssueRequest request);

    List<IssueResponse> getIssuesByProject(Long projectId);

    List<IssueResponse> getIssuesByOwner(Long ownerId);

    List<IssueResponse> getIssuesByAssignee(Long assigneeId);
}