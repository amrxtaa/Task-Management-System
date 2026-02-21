package com.tms.in.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="userrole")
@AllArgsConstructor
@NoArgsConstructor
@Data

public class UserRole {

    @Id
    private int UserRoleID;
   
	
	
	@Column
    private String roleName;

//




	

	
	
    
}
