package com.tms.in.Entity;
 
import java.util.Date;
import java.util.List;
import java.util.Set;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
 
@Entity
@Table(name = "project")
@AllArgsConstructor
@NoArgsConstructor
@Data
@Getter 
@Setter
public class Project {
	@Id
	private int project_id;
	@Column
	private String projectName;
	@Column
	private String description;
	@Column
	private Date startDate;
	@Column
	private Date endDate;

	
	@ManyToOne
	@JoinColumn(name = "user_id", referencedColumnName = "userId")
	private User user;
	
	@OneToMany(mappedBy = "project")
	private List<Task> tasks;
	
}

