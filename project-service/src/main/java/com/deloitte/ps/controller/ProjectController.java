package com.deloitte.ps.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.deloitte.ps.entity.Project;
import com.deloitte.ps.exception.OwnerNotFoundException;
import com.deloitte.ps.exception.ProjectNotFoundException;
import com.deloitte.ps.service.ProjectService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/projects")
@Tag(name = "Project Controller", description = "APIs for managing projects")
public class ProjectController {

    private final ProjectService projectService;

    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }
    /**
	 * Get project by ID
	 * @param projectId
	 * @return ResponseEntity with project details
	 * @throws ProjectNotFoundException if project not found
	 */
    @Operation(summary = "Get project by ID")
    @GetMapping("/{projectId}")
    public ResponseEntity<?> getProjectById(@PathVariable("projectId") int projectId)throws ProjectNotFoundException {
        return ResponseEntity.ok(projectService.getProjectById(projectId));
    }
    
    /**
	 * Get all projects
	 */
    @Operation(summary = "Get all projects")
    @GetMapping("/")
    public ResponseEntity<?> getAllProjects() {
        return ResponseEntity.ok(projectService.getAllProjects());
    }
    /**
     * Create a new project
     * @param project
     * @return
     * @throws OwnerNotFoundException
     */
    @Operation(summary = "Create a new project")
    @PostMapping("/")
    public ResponseEntity<?> createProject(@Valid @RequestBody Project project) throws OwnerNotFoundException {
        return ResponseEntity.status(HttpStatus.CREATED).body(projectService.createProject(project));
    }
    
    /**
	 * Update an existing project
	 * @param projectId
	 * @param project
	 * @return ResponseEntity with updated project details
	 * @throws ProjectNotFoundException if project not found
	 */
    @Operation(summary = "Update an existing project")
    @PutMapping("/{projectId}")
    public ResponseEntity<?> updateProject(@PathVariable("projectId") int projectId,@Valid @RequestBody Project project)throws ProjectNotFoundException {
        return ResponseEntity.ok(projectService.updateProject(projectId, project));
    }
    
    /**
	 * Delete a project by ID
	 * @param projectId
	 * @return ResponseEntity with no content
	 * @throws ProjectNotFoundException if project not found
	 * */
    @Operation(summary = "Delete a project by ID")
    @DeleteMapping("/{projectId}")
    public ResponseEntity<?> deleteProject(@PathVariable("projectId") int projectId) throws ProjectNotFoundException{
        projectService.deleteProject(projectId);
        return ResponseEntity.noContent().build();
    }
    
    /**
	 * Get issues by project ID
	 * @param projectId
	 * @return ResponseEntity with list of issues
	 * @throws ProjectNotFoundException if project not found
	 */
    @Operation(summary = "Get issues by project ID")
    @GetMapping("/{projectId}/issues")
    public ResponseEntity<?> getIssuesByProject(@PathVariable("projectId") int projectId)throws ProjectNotFoundException {
        return ResponseEntity.ok(projectService.getIssuesByProject(projectId));
    }
    
    /**
	 * Get issues by project name
	 * @param projectName
	 * @return ResponseEntity with list of issues
	 * @throws ProjectNotFoundException if project not found
	 */
    @Operation(summary = "Get issues by project name")
    @GetMapping("/projectName/{projectName}/issues")
    public ResponseEntity<?> getIssuesByProjectName(@PathVariable("projectName") String projectName) throws ProjectNotFoundException {
		return ResponseEntity.ok(projectService.getIssuesByProjectName(projectName));
	}
    
    /**
	 * Get projects by owner ID
	 * @param ownerId
	 * @return ResponseEntity with list of projects
	 */
    @Operation(summary = "Get projects by owner ID")
    @GetMapping("/owner/{ownerId}")
	public ResponseEntity<?> getProjectsByOwner(@PathVariable("ownerId") int ownerId) {
		return ResponseEntity.ok(projectService.getProjectsByOwner(ownerId));
	}
}
