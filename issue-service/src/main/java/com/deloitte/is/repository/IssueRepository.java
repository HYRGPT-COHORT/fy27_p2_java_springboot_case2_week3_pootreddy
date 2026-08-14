package com.deloitte.is.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.deloitte.is.entity.Issue;
import java.util.List;


@Repository
public interface IssueRepository extends JpaRepository<Issue, Integer>{
	
	List<Issue> findByAssignee(int assignee);
	List<Issue> findByProject(int projectId);
	@Query("SELECT i FROM Issue i WHERE i.created_by = :ownerId")
	List<Issue> findByOwnerId(int ownerId);
	

}
