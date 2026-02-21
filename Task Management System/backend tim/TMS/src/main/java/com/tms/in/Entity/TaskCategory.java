package com.tms.in.Entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
 
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Getter 
@Setter
@Table(name="taskcategory")
public class TaskCategory {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
 
	@ManyToOne
	@JoinColumn(name = "taskId", referencedColumnName = "taskid")
	@JsonIgnore
	 private Task task;
 
	@ManyToOne
	@JoinColumn(name ="categoryId", referencedColumnName = "categoryId")
	private Category category;
	//
 

}