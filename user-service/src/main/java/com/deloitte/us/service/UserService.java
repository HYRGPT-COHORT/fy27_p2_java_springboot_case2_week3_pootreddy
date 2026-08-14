package com.deloitte.us.service;

import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;

import com.deloitte.us.dto.IssueDTO;
import com.deloitte.us.dto.ProjectDTO;
import com.deloitte.us.entity.User;
import com.deloitte.us.exception.UserAlreadyExistsException;
import com.deloitte.us.exception.UserNotFoundException;

public interface UserService {
	public List<User> getAllUsers();
	public User addUser(User user) throws UserAlreadyExistsException;
	Optional<User> checkUserExistsOrNot(User user) throws UserNotFoundException;
	User getUserById(int user_id) throws UserNotFoundException;
	Optional<User> getUserByEmail(String email) throws UserNotFoundException;
	ResponseEntity<List<IssueDTO>> getIssuesByUserId(int user_id)  throws UserNotFoundException ;
	List<IssueDTO> getIssuesByUserName(String username) throws UserNotFoundException;
	List<ProjectDTO> getProjectsByUserId(int userId) throws UserNotFoundException;
}

