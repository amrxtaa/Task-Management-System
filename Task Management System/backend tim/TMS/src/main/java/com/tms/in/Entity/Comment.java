package com.tms.in.Entity;

import java.sql.Date;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Comment {
	
	@Id
	private int commentId;
	@Column
	private String text;
	@Column
	private LocalDateTime createdAt;
	
	@ManyToOne
	@JoinColumn(name = "taskid",referencedColumnName = "taskid")
	private Task task;
	
	@ManyToOne
	@JoinColumn(name = "user_id",referencedColumnName = "userId")
	private User user;
	

	public void setTaskId(int taskid) {
		// TODO Auto-generated method stub
		
	}


}
