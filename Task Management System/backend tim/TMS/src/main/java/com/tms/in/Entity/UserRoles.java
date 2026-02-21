package com.tms.in.Entity;
 
 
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
public class UserRoles {

	public UserRoles(User user, UserRole userRole) {
		super();
		this.user = user;
		this.userRole = userRole;
	}

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	@ManyToOne
	@JoinColumn(name = "user_id", referencedColumnName = "userId")
	@JsonIgnore
	private User user;

	@ManyToOne
	@JoinColumn(name ="UserRoleId", referencedColumnName = "UserRoleId")
	private UserRole userRole;
	
	//

	
	
}