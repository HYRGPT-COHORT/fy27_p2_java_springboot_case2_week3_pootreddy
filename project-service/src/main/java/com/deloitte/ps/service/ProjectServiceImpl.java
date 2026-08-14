package com.deloitte.ps.service;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.deloitte.ps.client.IssueFeign;
import com.deloitte.ps.client.UserFeign;
import com.deloitte.ps.dto.IssueDTO;
import com.deloitte.ps.dto.UserDTO;
import com.deloitte.ps.entity.Project;
import com.deloitte.ps.exception.OwnerNotFoundException;
import com.deloitte.ps.exception.ProjectNotFoundException;
import com.deloitte.ps.repository.ProjectRepository;

@Service
public class ProjectServiceImpl implements ProjectService {
	
	private final IssueFeign issueFeign;
    private final ProjectRepository projectRepository;
    private final UserFeign userFeign;
    

    public ProjectServiceImpl(ProjectRepository projectRepository, IssueFeign issueFeign, UserFeign userFeign) {
        this.projectRepository = projectRepository;
        this.issueFeign = issueFeign;
        this.userFeign = userFeign;
    }

    @Override
    public Project getProjectById(int projectId) throws ProjectNotFoundException {
        return projectRepository.findById(projectId)
                .orElseThrow(() -> new ProjectNotFoundException("Project not found"));
    }

    @Override
    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }
    @Override
    public Project createProject(Project project) throws OwnerNotFoundException {
    	UserDTO user = userFeign.getUserById(project.getProjectOwner());
    	if(user!= null&&user.getRole()!=null && user.getRole().equals("projectOwner")) {
    		
    	} else {
    		throw new OwnerNotFoundException("Project owner not found or invalid role");
    	}
        return projectRepository.save(project);
    }

    @Override
    public Project updateProject(int projectId, Project project) throws ProjectNotFoundException {
        Project existingProject = projectRepository.findById(projectId)
                .orElseThrow(() -> new ProjectNotFoundException("Project not found"));
        existingProject.setProjectName(project.getProjectName());
        existingProject.setProjectOwner(project.getProjectOwner());
        existingProject.setStartDate(project.getStartDate());
        existingProject.setEndDate(project.getEndDate());

        return projectRepository.save(existingProject);
    }

    @Override
    public void deleteProject(int projectId) throws ProjectNotFoundException {
        Project existingProject = projectRepository.findById(projectId)
                .orElseThrow(() -> new ProjectNotFoundException("Project not found"));
        projectRepository.delete(existingProject);
    }

	@Override
	public List<IssueDTO> getIssuesByProject(int projectId) throws ProjectNotFoundException {
		projectRepository.findById(projectId).orElseThrow(() -> new ProjectNotFoundException("Project not found"));
		return issueFeign.getIssuesByProject(projectId);
	}

	@Override
	public List<IssueDTO> getIssuesByProjectName(String projectName) throws ProjectNotFoundException {
		Project project = projectRepository.findByProjectName(projectName);
		if (project == null) {
			throw new ProjectNotFoundException("Project not found");
		}
		return issueFeign.getIssuesByProject(project.getProjectId());
	}

	@Override
	public List<Project> getProjectsByOwner(int ownerId) {
		userFeign.getUserById(ownerId); 
		return projectRepository.findByProjectOwner(ownerId);
	}
}
