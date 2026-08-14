package com.its.issueservice.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.its.issueservice.client.ProjectClient;
import com.its.issueservice.client.UserClient;
import com.its.issueservice.dto.IssueRequest;
import com.its.issueservice.dto.IssueResponse;
import com.its.issueservice.entity.Issue;
import com.its.issueservice.exception.IssueNotFoundException;
import com.its.issueservice.exception.ProjectNotFoundException;
import com.its.issueservice.exception.ResourceNotFoundException;
import com.its.issueservice.repository.IssueRepository;

import feign.FeignException;

@Service
@Transactional
public class IssueServiceImpl implements IssueService {

    private final IssueRepository issueRepository;
    private final ProjectClient projectClient;
    private final UserClient userClient;

    public IssueServiceImpl(IssueRepository issueRepository,ProjectClient projectClient,UserClient userClient) {
        this.issueRepository = issueRepository;
        this.projectClient=projectClient;
        this.userClient=userClient;
    }

    @Override
    public IssueResponse createIssue(IssueRequest request) {
    	
    	//checking weather the project exists or not before pushing the issue into issue_db
    	try {
    	projectClient.getProjectById(request.getProject());
    	}catch (FeignException.NotFound ex) {
    		throw new ProjectNotFoundException(request.getProject());
    	}
    	//checking weather the users exists or not 
    	try {
    	userClient.getUserById(request.getCreatedBy());
    	}catch(FeignException.NotFound ex) {
    		throw new ResourceNotFoundException("user not found with createdById:"+request.getCreatedBy());
    	}
    	try {
    	userClient.getUserById(request.getAssignee());
    	}catch(FeignException.NotFound ex) {
    		throw new ResourceNotFoundException("user not found with assignee id :"+request.getAssignee());
    	}
        Issue issue = new Issue();

        issue.setSummary(request.getSummary());
        issue.setDescription(request.getDescription());
        issue.setPriority(request.getPriority());
        issue.setStatus(request.getStatus());
        issue.setCreatedOnDate(request.getCreatedOnDate());
        issue.setLastUpdated(request.getLastUpdated());
        issue.setProject(request.getProject());
        issue.setCreatedBy(request.getCreatedBy());
        issue.setAssignee(request.getAssignee());
        issue.setSprint(request.getSprint());
        issue.setStoryPoint(request.getStoryPoint());
        issue.setTags(request.getTags());
        issue.setType(request.getType());

        Issue savedIssue = issueRepository.save(issue);

        return IssueResponse.fromEntity(savedIssue);
    }

    @Override
    @Transactional(readOnly = true)
    public IssueResponse getIssueById(Long id) {

        Issue issue = issueRepository.findById(id)
                .orElseThrow(() ->
                        new IssueNotFoundException(id)
                );

        return IssueResponse.fromEntity(issue);
    }

    @Override
    @Transactional(readOnly = true)
    public List<IssueResponse> getAllIssues() {

        return issueRepository.findAll()
                .stream()
                .map(IssueResponse::fromEntity)
                .toList();
    }

    @Override
    public IssueResponse updateIssue(
            Long id,
            IssueRequest request) {

        Issue issue = issueRepository.findById(id)
                .orElseThrow(() ->
                        new IssueNotFoundException(id)
                );
        
        //checking weather project and the respective users exists in the project_db,user_db
        //using respective feign clients.
        try {
        projectClient.getProjectById(request.getProject());
        }catch(FeignException.NotFound ex) {
        	throw new ProjectNotFoundException(request.getProject());
        }
        
        try {
        userClient.getUserById(request.getCreatedBy());
        }catch (FeignException.NotFound ex) {
        	throw new ResourceNotFoundException("User Not Found with createId id:"+request.getCreatedBy());
        }
        
        try {
        userClient.getUserById(request.getAssignee());
        }catch(FeignException.NotFound ex) {
        	throw new ResourceNotFoundException("User not Found with AsigneeId:"+request.getAssignee());
        }
        
        
        issue.setSummary(request.getSummary());
        issue.setDescription(request.getDescription());
        issue.setPriority(request.getPriority());
        issue.setStatus(request.getStatus());

        /*
         * Normally createdOnDate should not change during
         * an update. However, the assignment allows issue
         * fields to be updated, so we accept it here.
         */
        issue.setCreatedOnDate(request.getCreatedOnDate());

        issue.setLastUpdated(request.getLastUpdated());
        issue.setProject(request.getProject());
        issue.setCreatedBy(request.getCreatedBy());
        issue.setAssignee(request.getAssignee());
        issue.setSprint(request.getSprint());
        issue.setStoryPoint(request.getStoryPoint());
        issue.setTags(request.getTags());
        issue.setType(request.getType());

        Issue updatedIssue = issueRepository.save(issue);

        return IssueResponse.fromEntity(updatedIssue);
    }

    @Override
    @Transactional(readOnly = true)
    public List<IssueResponse> getIssuesByProject(Long projectId) {
    	try {
    	projectClient.getProjectById(projectId);
    	}catch (FeignException.NotFound ex) {
    		throw new ProjectNotFoundException(projectId);
    	}
        return issueRepository.findByProject(projectId)
                .stream()
                .map(IssueResponse::fromEntity)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<IssueResponse> getIssuesByOwner(Long ownerId) {
    	
    	try {
    		userClient.getUserById(ownerId);
    	}catch(FeignException.NotFound ex) {
    		throw new ResourceNotFoundException("User not found with owner id:"+ownerId);
    	}

        return issueRepository.findByCreatedBy(ownerId)
                .stream()
                .map(IssueResponse::fromEntity)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<IssueResponse> getIssuesByAssignee(Long assigneeId) {
    	
    	try {
    		userClient.getUserById(assigneeId);
    	}catch(FeignException.NotFound ex) {
    		throw new ResourceNotFoundException("User not found with assignee id :"+assigneeId);
    		
    	}

        return issueRepository.findByAssignee(assigneeId)
                .stream()
                .map(IssueResponse::fromEntity)
                .toList();
    }
}