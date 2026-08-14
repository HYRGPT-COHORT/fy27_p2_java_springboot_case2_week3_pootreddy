package com.deloitte.ps.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.deloitte.ps.dto.UserDTO;

@FeignClient(name = "user-service")
public interface UserFeign {
@GetMapping("/api/users/{user_id}")
UserDTO getUserById(@PathVariable("user_id") int userId);
}