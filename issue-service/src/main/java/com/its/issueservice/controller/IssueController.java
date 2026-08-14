package com.its.issueservice.controller;

import com.its.issueservice.dto.IssueRequest;
import com.its.issueservice.dto.IssueResponse;
import com.its.issueservice.service.IssueService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/issues")
public class IssueController {

    private final IssueService issueService;

    public IssueController(IssueService issueService) {
        this.issueService = issueService;
    }

    // Create Issue
    @PostMapping
    public ResponseEntity<IssueResponse> createIssue(
            @Valid @RequestBody IssueRequest request) {

        IssueResponse response =
                issueService.createIssue(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    // Get All Issues
    @GetMapping
    public ResponseEntity<List<IssueResponse>> getAllIssues() {

        return ResponseEntity.ok(
                issueService.getAllIssues()
        );
    }

    // Get Issue By ID
    @GetMapping("/{id}")
    public ResponseEntity<IssueResponse> getIssueById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                issueService.getIssueById(id)
        );
    }

    // Update Issue
    @PutMapping("/{id}")
    public ResponseEntity<IssueResponse> updateIssue(
            @PathVariable Long id,
            @Valid @RequestBody IssueRequest request) {

        return ResponseEntity.ok(
                issueService.updateIssue(id, request)
        );
    }

    // Get Issues By Project
    @GetMapping("/project/{projectId}")
    public ResponseEntity<List<IssueResponse>> getIssuesByProject(
            @PathVariable Long projectId) {

        return ResponseEntity.ok(
                issueService.getIssuesByProject(projectId)
        );
    }

    // Get Issues By Owner
    @GetMapping("/owner/{ownerId}")
    public ResponseEntity<List<IssueResponse>> getIssuesByOwner(
            @PathVariable Long ownerId) {

        return ResponseEntity.ok(
                issueService.getIssuesByOwner(ownerId)
        );
    }

    // Get Issues By Assignee
    @GetMapping("/assignee/{assigneeId}")
    public ResponseEntity<List<IssueResponse>> getIssuesByAssignee(
            @PathVariable Long assigneeId) {

        return ResponseEntity.ok(
                issueService.getIssuesByAssignee(assigneeId)
        );
    }
}