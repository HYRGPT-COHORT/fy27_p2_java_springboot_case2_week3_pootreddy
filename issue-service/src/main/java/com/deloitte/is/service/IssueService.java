package com.deloitte.is.service;

import java.util.List;

import com.deloitte.is.entity.Issue;
import com.deloitte.is.exception.IssueNotFoundException;
import com.deloitte.is.exception.IssueValidationException;
import com.deloitte.is.exception.OwnerNotFoundException;
import com.deloitte.is.exception.ProjectNotFoundException;

public interface IssueService {
List<Issue> getIssuesByAssignee(int userId);
Issue getIssueById(int id) throws IssueNotFoundException;
Issue updateIssue(int id,Issue issue) throws IssueNotFoundException;
List<Issue> getAllIssues();
Issue createIssue(Issue issue) throws IssueValidationException;
List<Issue> getIssuesByProject(int projectId)throws ProjectNotFoundException;
List<Issue> getIssuesByOwner(int ownerId) throws OwnerNotFoundException;
}
