package com.deloitte.is.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserDTO {
	private String role;
	private String email;
	private String name;
	private String password;
	private String profile;
}
