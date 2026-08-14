package com.deloitte.is.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProjectDTO {
	private Integer projectId;
	private String projectName;
	private int projectOwner;
}
