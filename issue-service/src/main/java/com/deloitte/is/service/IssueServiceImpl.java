package com.deloitte.is.service;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.deloitte.is.client.ProjectFeign;
import com.deloitte.is.client.UserFeign;
import com.deloitte.is.dto.ProjectDTO;
import com.deloitte.is.entity.Issue;
import com.deloitte.is.exception.IssueNotFoundException;
import com.deloitte.is.exception.IssueValidationException;
import com.deloitte.is.exception.OwnerNotFoundException;
import com.deloitte.is.exception.ProjectNotFoundException;
import com.deloitte.is.repository.IssueRepository;

import feign.FeignException;

@Service
public class IssueServiceImpl implements IssueService{

	private final IssueRepository issueRepository;
	private final UserFeign userFeign;
	private final ProjectFeign projectFeign;
	 public IssueServiceImpl(IssueRepository issueRepository,UserFeign userFeign,ProjectFeign projectFeign) {
		 this.issueRepository=issueRepository;
		 this.userFeign=userFeign;
		 this.projectFeign=projectFeign;
	 }
	@Override
	public List<Issue> getIssuesByAssignee(int userId) {
		return issueRepository.findByAssignee(userId);
	}
	@Override
	public Issue getIssueById(int id) throws IssueNotFoundException{
		return issueRepository.findById(id).orElseThrow(()-> new IssueNotFoundException("Issue with id "+id+" Not found"));
		
	}
	@Override
	public Issue updateIssue(int id, Issue issue) throws IssueNotFoundException {
		Issue existingIssue=issueRepository.findById(id).orElseThrow(()-> new IssueNotFoundException("Issue with id "+id+" Not found"));
		existingIssue.setAssignee(issue.getAssignee());
		existingIssue.setLast_updated(issue.getLast_updated());
		existingIssue.setProject(issue.getProject());
		existingIssue.setDescription(issue.getDescription());
		existingIssue.setSummary(issue.getSummary());
		existingIssue.setPriority(issue.getPriority());
		existingIssue.setStatus(issue.getStatus());
		existingIssue.setSprint(issue.getSprint());
		existingIssue.setStory_point(issue.getStory_point());
		existingIssue.setTags(issue.getTags());
		return issueRepository.save(existingIssue);
	}
	@Override
	public List<Issue> getAllIssues() {
		return issueRepository.findAll();
	}
	@Override
	public Issue createIssue(Issue issue) throws IssueValidationException {
		try {
		userFeign.getUserById(issue.getAssignee());
		}catch(FeignException e) {
			throw new IssueValidationException("User with ID: " + issue.getAssignee() + " not found");
		}
		ProjectDTO project;
		try {
			project=projectFeign.getProjectById(issue.getProject());
		}catch(FeignException e) {
			throw new IssueValidationException("Project with ID: " + issue.getProject() + " not found");
		}
		
		if(project.getProjectOwner()!=issue.getCreated_by()) {
			throw new IssueValidationException("User with id "+issue.getCreated_by()+" is not the owner of project "+issue.getProject());
		}
		return issueRepository.save(issue);
	}
	@Override
	public List<Issue> getIssuesByProject(int projectId) throws ProjectNotFoundException{
		try {
			projectFeign.getProjectById(projectId);
		}catch(FeignException e) {
			throw new ProjectNotFoundException("user with id "+projectId+" not found");
		}
		return issueRepository.findByProject(projectId);
	}
	@Override
	public List<Issue> getIssuesByOwner(int ownerId) throws OwnerNotFoundException{
		try {
			userFeign.getUserById(ownerId);
		}catch(FeignException e) {
			throw new OwnerNotFoundException("User with id "+ownerId+" not found");
		}
		return issueRepository.findByOwnerId(ownerId);
	}
	
	
}
