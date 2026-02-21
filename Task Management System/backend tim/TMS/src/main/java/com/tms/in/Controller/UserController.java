package com.tms.in.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.tms.in.Entity.User;
import com.tms.in.Repository.TaskRepository;
import com.tms.in.Repository.UserRepository;

import jakarta.persistence.EntityNotFoundException;


@RestController
@RequestMapping(value="/api/users")
public class UserController {

	public UserRepository userRepository;
	public TaskRepository taskRepository;
	 
	 @Autowired
	    public UserController(UserRepository userRepository) {
		 super();
	        this.userRepository = userRepository;
	        
	    }
	 @GetMapping(value ="/all")
	 public List<User> getAllUser(){
		 return userRepository.findAll();
	 }
	 

	 @GetMapping(value="/{userId}")
		public Optional<User> getUserById(@PathVariable Integer userId) {
			  Optional<User> opt = userRepository.findById(userId);
			  return opt;
		}	


	 @GetMapping("/email-domain/{domain}")
	    public List<User> getUsersByDomain(@PathVariable String domain) {
	        return userRepository.findByEmailContaining("@" + domain);
	    }
	 
	 @GetMapping("/authenticate")
	    public String authenticateUser(@RequestParam String username, @RequestParam String password) {
	       
	        User user = userRepository.findByUsernameAndPassword(username, password);

	        if (user != null) {
	            return "User authenticated successfully!";
	        } else {
	            return "Authentication failed!";
	        }
}
	 @GetMapping("/completed-tasks")
	    public ResponseEntity<List<User>> getUsersWithCompletedTasks() {
	        List<User> usersWithCompletedTasks = userRepository.findByTasksStatus("Completed");
	        return ResponseEntity.ok(usersWithCompletedTasks);
	    }

	 @GetMapping(value="/most-tasks")              
		public Object[] getMaxUserIdWithEntries() {
	        return userRepository.findUserIdWithMaxEntries();
    }
	 
	 
	 @GetMapping("/search/{name}")
	    public List<User> searchUsersByName(@PathVariable String name) {
	        return userRepository.findByFullNameContainingIgnoreCase(name);
	    }
	 
	 @PostMapping("/post")
	    public ResponseEntity<User> addUser(@RequestBody User user) {
	        User savedUser = userRepository.save(user);
	        return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
	    }
	 @PutMapping("/update/{userId}")
	    public ResponseEntity<?> updateUser(@PathVariable Integer userId, @Validated @RequestBody User updatedUser) {
	        try {
	            User user = userRepository.findById(userId)
	                    .orElseThrow(() -> new EntityNotFoundException("User not found with id: " + userId));

	            user.setUsername(updatedUser.getUsername());
	            user.setPassword(updatedUser.getPassword());
	            user.setEmail(updatedUser.getEmail());
	            user.setFullName(updatedUser.getFullName());
	            
	            userRepository.save(user);

	            return ResponseEntity.ok().body("User updated successfully");
	        } catch (EntityNotFoundException e) {
	            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
	        } catch (Exception e) {
	            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("An error occurred while updating the user");
	        }
	    }
	}

	 
