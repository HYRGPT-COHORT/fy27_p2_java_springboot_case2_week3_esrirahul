package com.its.issueservice.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.its.issueservice.entity.Issue;

public interface IssueRepository  extends JpaRepository<Issue,Long>{
	List<Issue> findByProject(long project);
	List<Issue> findByCreatedBy(Long createdBy);
	
	List<Issue> findByAssignee(Long assignee);
	
}
