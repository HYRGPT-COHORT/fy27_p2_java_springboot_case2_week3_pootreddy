package com.deloitte.is.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.deloitte.is.entity.Issue;
import com.deloitte.is.exception.IssueNotFoundException;
import com.deloitte.is.exception.IssueValidationException;
import com.deloitte.is.exception.OwnerNotFoundException;
import com.deloitte.is.exception.ProjectNotFoundException;
import com.deloitte.is.service.IssueService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RequestMapping("/api/issues")
@RestController
@Tag(name = "Issue Controller", description = "APIs for managing issues")
public class IssueController {

	final IssueService issueService;
	
	public IssueController(IssueService issueService) {
		this.issueService=issueService;
	}
	/**
	 * Get issue by ID
	 * @param id
	 * @return ResponseEntity with issue details
	 * @throws IssueNotFoundException if issue not found
	 */
	@Operation(summary = "Get issue by ID")
	@GetMapping("{id}")
	public ResponseEntity<?> getIssuesById(@PathVariable("id") int id) throws IssueNotFoundException{
		return ResponseEntity.ok(issueService.getIssueById(id));
	}
	/**
	 * Get issues by assignee ID
	 * @param user_id
	 * @return ResponseEntity with list of issues assigned to the user
	 */
	@Operation(summary = "Get issues by assignee ID")
	@GetMapping("/assignee/{user_id}")
	public ResponseEntity<?> getIssuesByAssignee(@PathVariable("user_id") int user_id){
		return ResponseEntity.ok(issueService.getIssuesByAssignee(user_id));
	}
	
	/**
	 * Update an existing issue
	 * @param id
	 * @param issue
	 * @return ResponseEntity with updated issue details
	 * @throws IssueNotFoundException if issue not found
	 */
	@Operation(summary = "Update an existing issue")
	@PutMapping("{id}")
	public ResponseEntity<?> updateIssue(@PathVariable("id") int id,@Valid @RequestBody Issue issue) throws IssueNotFoundException{
		return ResponseEntity.ok(issueService.updateIssue(id, issue));
	}
	
	/**
	 * Get all issues
	 * @return ResponseEntity with list of all issues
	 */
	@Operation(summary = "Get all issues")
	@GetMapping("/")
	public ResponseEntity<?> getAllIssues(){
		return ResponseEntity.ok(issueService.getAllIssues());
	}
	
	/**
	 * Create a new issue
	 * @param issue
	 * @return ResponseEntity with created issue details
	 * @throws IssueValidationException if issue validation fails
	 */
	@Operation(summary = "Create a new issue")
	@PostMapping("/")
	public ResponseEntity<?> createIssue(@Valid @RequestBody Issue issue)throws IssueValidationException{
		return ResponseEntity.status(HttpStatus.CREATED).body(issueService.createIssue(issue));
	}
	
	/**
	 * Get issues by project ID
	 * @param projectId
	 * @return ResponseEntity with list of issues for the project
	 * @throws ProjectNotFoundException if project not found
	 */
	@Operation(summary = "Get issues by project ID")
	@GetMapping("/project/{projectId}")
	public ResponseEntity<?> getIssuesByProject(@PathVariable("projectId") int projectId) throws ProjectNotFoundException{
		return ResponseEntity.ok(issueService.getIssuesByProject(projectId));
	}
	
	/**
	 * Get issues by owner ID
	 * @param ownerId
	 * @return ResponseEntity with list of issues for the owner
	 * @throws OwnerNotFoundException if owner not found
	 */
	@Operation(summary = "Get issues by owner ID")
	@GetMapping("/owner/{ownerId}")
	public ResponseEntity<?> getIssuesByOwner(@PathVariable("ownerId") int ownerId) throws OwnerNotFoundException{
		return ResponseEntity.ok(issueService.getIssuesByOwner(ownerId));
	}
}
