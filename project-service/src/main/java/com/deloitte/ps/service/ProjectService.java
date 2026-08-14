package com.deloitte.ps.service;

import java.util.List;
import com.deloitte.ps.dto.IssueDTO;
import com.deloitte.ps.entity.Project;
import com.deloitte.ps.exception.OwnerNotFoundException;
import com.deloitte.ps.exception.ProjectNotFoundException;

public interface ProjectService {
	Project getProjectById(int projectId)throws ProjectNotFoundException;
    List<Project> getAllProjects();
    Project createProject(Project project) throws OwnerNotFoundException;
    Project updateProject(int projectId, Project project) throws ProjectNotFoundException;
    void deleteProject(int projectId) throws ProjectNotFoundException;
    List<IssueDTO> getIssuesByProject(int projectId) throws ProjectNotFoundException;
    List<IssueDTO> getIssuesByProjectName(String projectName) throws ProjectNotFoundException;
    List<Project> getProjectsByOwner(int ownerId);
}
