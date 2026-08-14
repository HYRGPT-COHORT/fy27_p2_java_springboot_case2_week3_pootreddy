package com.deloitte.us.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.deloitte.us.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User,Integer>{

	@Query("SELECT u from User u WHERE u.email=?1 and u.password=?2")
	Optional<User> findUserByEmailandPassword(String email,String password);
	
	Optional<User> findByEmail(String email);
	
	Optional<User> findById(int user_id);
	
	User findByName(String name);
}
