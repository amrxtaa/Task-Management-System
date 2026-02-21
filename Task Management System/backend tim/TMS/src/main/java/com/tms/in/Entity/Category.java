package com.tms.in.Entity;


import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "category")
public class Category {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private int categoryId;
	@Column
	private String categoryName;
	//
	@OneToMany(mappedBy = "category",fetch = FetchType.LAZY)
    @JsonIgnore
      private List<TaskCategory> taskcategory;
	public void setCategoryId(int categoryId2) {
		// TODO Auto-generated method stub
		
	}
	
}