package com.deloitte.us.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.context.annotation.Description;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.deloitte.us.dto.IssueDTO;
import com.deloitte.us.dto.LoginDTO;
import com.deloitte.us.dto.UserDTO;
import com.deloitte.us.dto.UserResponseDTO;
import com.deloitte.us.entity.User;
import com.deloitte.us.exception.UserAlreadyExistsException;
import com.deloitte.us.exception.UserNotFoundException;
import com.deloitte.us.service.UserService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;


@RestController
@RequestMapping("/api/users")
@Tag(name = "User Controller", description = "APIs for managing users")
public class UserController {
	
	private final UserService userService;
	
	public UserController(UserService userService) {
		this.userService = userService;
	}
	
	
	/**
	 * Here I am getting the list of users from user database
	 * @return
	 */
	@GetMapping("/")
	@Operation(summary = "Get all users")
	public ResponseEntity<?> getAllUsers() {
		List<User> users= userService.getAllUsers();
		return ResponseEntity.ok(users);	
	}
	
	/**
	 * Here adding new user to the user database if user exists in the database it throws exception
	 * @param user
	 * @return
	 * @throws UserAlreadyExistsException
	 * @throws UserNotFoundException
	 */
	@PostMapping("/")
	@Operation(summary = "Add a new user")
	public ResponseEntity<?> addUser(@Valid @RequestBody User user) throws UserAlreadyExistsException, UserNotFoundException {
			UserDTO newUser = new UserDTO();
			userService.addUser(user);
			newUser.setEmail(user.getEmail());
			newUser.setName(user.getName());
			newUser.setPassword(user.getPassword());
			newUser.setRole(user.getRole());
			newUser.setProfile(user.getProfile());
			return ResponseEntity.status(HttpStatus.CREATED).body(newUser);

	}
	
	
	/**
	 * Here I am checking the user exists or not in the database if exists it returns the login details
	 * @param user
	 * @return
	 * @throws UserNotFoundException
	 */
	@PostMapping("login")
	@Operation(summary = "Check if user exists and return login details")
	public ResponseEntity<?> createUser(@Valid @RequestBody User user) throws UserNotFoundException{
		LoginDTO loginDto=new LoginDTO();
		Optional<User> existingUser=userService.checkUserExistsOrNot(user);
		if(existingUser.isPresent()) {
			loginDto.setEmail(user.getEmail());
			loginDto.setPassword(user.getPassword());
			loginDto.setRole(user.getRole());
		}
		return ResponseEntity.ok(loginDto);
	}
	
	
	/**
	 * Here I am getting the user details by user id if user not found it throws exception
	 * @param user_id
	 * @return
	 * @throws UserNotFoundException
	 */
	@GetMapping("/{user_id}")
	@Operation(summary = "Get user details by user ID")
	public ResponseEntity<?> getUserById(@PathVariable("user_id") Integer user_id) throws UserNotFoundException{
		UserResponseDTO userDto=new UserResponseDTO();
		User user=userService.getUserById(user_id);
		userDto.setEmail(user.getEmail());
		userDto.setName(user.getName());
		userDto.setRole(user.getRole());
		userDto.setProfile(user.getProfile());
		return ResponseEntity.ok(userDto);
	}
	
	/**
	 * Here I am getting the list of issues assigned to the user by user id if user not found it throws exception
	 * @param user_id
	 * @return
	 * @throws UserNotFoundException
	 */
	@GetMapping("/{user_id}/issues")
	@Operation(summary = "Get issues by user ID")
	public ResponseEntity<?> getIssuesByUserId(@PathVariable("user_id") Integer user_id)  throws UserNotFoundException {
		return userService.getIssuesByUserId(user_id); 
	}
	
	/**
	 * Here I am getting the list of issues assigned to the user by user name if user not found it throws exception
	 * @param username
	 * @return
	 * @throws UserNotFoundException
	 */
	@GetMapping("/username/{username}/issues")
	@Operation(summary = "Get issues by user name")
	public ResponseEntity<?> getIssuesByUserName(@PathVariable("username") String username) throws UserNotFoundException{
		return ResponseEntity.ok(userService.getIssuesByUserName(username));
	}
	
	/**
	 * Here I am getting the list of projects assigned to the user by user id if user not found it throws exception
	 * @param userId
	 * @return
	 * @throws UserNotFoundException
	 */
	@GetMapping("/{userId}/projects")
	@Operation(summary = "Get projects by user ID")
	public ResponseEntity<?> getProjectsByUserId(@PathVariable int userId) throws UserNotFoundException {
	    return ResponseEntity.ok().body(userService.getProjectsByUserId(userId));
	}
	
}
