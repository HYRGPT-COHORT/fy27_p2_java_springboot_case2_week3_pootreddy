package com.deloitte.us.service;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.deloitte.us.client.IssueFeign;
import com.deloitte.us.dto.IssueDTO;
import com.deloitte.us.dto.ProjectDTO;
import com.deloitte.us.entity.User;
import com.deloitte.us.exception.UserAlreadyExistsException;
import com.deloitte.us.exception.UserNotFoundException;
import com.deloitte.us.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {
	private final UserRepository userRepository;
	private final IssueFeign issueFeign;
	private final RestTemplate restTemplate;
	
	public UserServiceImpl(UserRepository userRepository,IssueFeign issueFeign,RestTemplate restTemplate) {
		this.userRepository = userRepository;
		this.issueFeign=issueFeign;
		this.restTemplate=restTemplate;
	}
	
	@Override
	public List<User> getAllUsers() {
		return userRepository.findAll();
	}

	@Override
	public User addUser(User user) throws UserAlreadyExistsException {
		if(userRepository.findByEmail(user.getEmail()).isPresent()) {
			throw new UserAlreadyExistsException("User with email " + user.getEmail() + " already exists");
		}
		return userRepository.save(user);
	}
	
	@Override
	public Optional<User> checkUserExistsOrNot(User user) throws UserNotFoundException {
		Optional<User> userExists=userRepository.findUserByEmailandPassword(user.getEmail(),user.getPassword());
		if(userExists.isEmpty()) {
			throw new UserNotFoundException("Invalid email or password");
		}
		return userExists;
	}

	@Override
	public User getUserById(int user_id) throws UserNotFoundException {
		return userRepository.findById(user_id).orElseThrow(()-> new UserNotFoundException("User with id "+user_id+" not exists"));
	}

	@Override
	public Optional<User> getUserByEmail(String email) throws UserNotFoundException {
		Optional<User> user=userRepository.findByEmail(email);
		if(user.isEmpty()) {
			throw new UserNotFoundException("User with email "+email+" not found");
		}
		return user;
	}

	@Override
	public ResponseEntity<List<IssueDTO>> getIssuesByUserId(int user_id) throws UserNotFoundException {
		userRepository.findById(user_id).orElseThrow(()-> new UserNotFoundException("User with id "+user_id+" not exists"));
		return issueFeign.getIssuesByAssignee(user_id);
	}

	@Override
	public List<IssueDTO> getIssuesByUserName(String username) throws UserNotFoundException {
		User user=userRepository.findByName(username);
		if(user==null) {
			throw new UserNotFoundException("User with name "+username+" not found");
		}
		ResponseEntity<List<IssueDTO>> response=issueFeign.getIssuesByAssignee(user.getUser_id());
		return response.getBody();
	}
	
	@Override
	public List<ProjectDTO> getProjectsByUserId(int userId) throws UserNotFoundException {
	    Optional<User> user = userRepository.findById(userId);
	    if (user.isEmpty()) {
	        throw new UserNotFoundException("User with id " + userId + " not found");
	    }
	    String url ="http://project-service/api/projects/owner/" + userId;
	    ProjectDTO[] projects = restTemplate.getForObject(url, ProjectDTO[].class);
	    return Arrays.asList(projects);
	}
	
	
}
