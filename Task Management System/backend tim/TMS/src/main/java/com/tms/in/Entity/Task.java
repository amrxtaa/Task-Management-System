package com.tms.in.Entity;
 
 
import java.sql.Date;
import com.fasterxml.jackson.annotation.JsonIgnore;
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
 
public class Task {

	@Id
	private int taskid;
	@Column
	private String taskname;
	@Column
	private String description;
	@Column
	private Date due_date;
	@Column
	private String priority;
	@Column
	private String status;
	
	@ManyToOne
	@JsonIgnore
	@JoinColumn(name = "project_id",referencedColumnName = "project_id")
	private Project project;

	@ManyToOne
	@JsonIgnore
	@JoinColumn(name = "user_id")
	private User User;
	 
	 
	 public void setTaskId(int taskid) {
			}
	 
	
	

		
}
