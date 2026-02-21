package com.tms.in.Controller;



import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.tms.in.Entity.User;
import com.tms.in.Entity.UserRole;
import com.tms.in.Entity.UserRoles;
import com.tms.in.Repository.UserRepository;
import com.tms.in.Repository.UserRoleRepository;
import com.tms.in.Repository.UserRolesRepository;



@RestController
@RequestMapping(value = "/api/userroles")
public class UserRolesController {
	private UserRolesRepository userRolesRepository;
	private UserRepository userRepository;
	private UserRoleRepository userRoleRepository;
	@Autowired
	public UserRolesController(UserRolesRepository userRolesRepository,UserRepository userRepository, UserRoleRepository userRoleRepository) {
		super();
		this.userRolesRepository = userRolesRepository;
		this.userRepository = userRepository;
		this.userRoleRepository = userRoleRepository;
	}

	@GetMapping("/user/{userId}")
	public List<UserRole> getUserRolesByUserId(@PathVariable int userId) {
	    List<UserRole> userRole = userRolesRepository.findRolesofaUserByUserId(userId);
	    return userRole;
	}
	
	@GetMapping("/by-userrole/{userRoleId}")
	public List<User> getAllUsersByUserRoleId(@PathVariable int userRoleId) {
	    List<User> user = userRolesRepository.findAllUsersByUserRoleId(userRoleId);
	    return user;
	}
	
	
	
}
//
