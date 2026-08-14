package com.deloitte.us.dto;

import java.sql.Date;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class IssueDTO {
	private Integer issue_id;
	private int assignee;
	private Date created_on;
	private Date last_updated;
	private int project;
	private String description;
	private String summary;
	private String priority;
	private String status;
	private int created_by;
	private String sprint;
	private int story_point;
	private String tags;
	
}
