package com.its.issueservice.exception;

public class IssueNotFoundException extends RuntimeException{
	public IssueNotFoundException(Long issueId) {
		super("Issues not found for with issue id :"+issueId);
	}
}
