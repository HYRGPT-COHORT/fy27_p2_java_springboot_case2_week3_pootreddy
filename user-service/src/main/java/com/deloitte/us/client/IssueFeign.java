package com.deloitte.us.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.deloitte.us.dto.IssueDTO;

@FeignClient(name="issue-service")
public interface IssueFeign {
	@GetMapping("/api/issues/assignee/{user_id}")
	public ResponseEntity<List<IssueDTO>> getIssuesByAssignee(@PathVariable("user_id") int user_id);
	
	@GetMapping("/api/issues/owner/{ownerId}")
	List<IssueDTO> getIssuesByOwner(@PathVariable("ownerId") int ownerId);
}
