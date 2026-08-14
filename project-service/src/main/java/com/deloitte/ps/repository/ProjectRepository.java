package com.deloitte.ps.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.deloitte.ps.entity.Project;

@Repository
public interface ProjectRepository extends JpaRepository<Project, Integer>{
	Project findByProjectName(String projectName);
	List<Project> findByProjectOwner(int ownerId);
}
