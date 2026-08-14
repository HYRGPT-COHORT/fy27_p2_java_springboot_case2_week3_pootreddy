package com.deloitte.is.entity;

import java.sql.Date;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Issue {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer issue_id;
	@NotNull(message = "Assignee is mandatory")
	private int assignee;
	private Date created_on;
	private Date last_updated;
	@NotNull(message = "Project is mandatory")
	private int project;
	@NotBlank(message = "Description is mandatory")
	private String description;
	@NotBlank(message = "Summary is mandatory")
	private String summary;
	private Priority priority;
	private Status status;
	private int created_by;
	@NotBlank(message = "Sprint is mandatory")
	private String sprint;
	@NotNull(message = "Story point is mandatory")
	private int story_point;
	@NotBlank(message = "Tags are mandatory")
	private String tags;
	
}
