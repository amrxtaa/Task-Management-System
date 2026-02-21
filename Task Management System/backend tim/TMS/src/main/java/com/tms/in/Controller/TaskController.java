 package com.tms.in.Controller;
 


import java.util.List;
import java.util.Optional;

 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
 

import com.tms.in.Entity.Project;
import com.tms.in.Entity.Task;
import com.tms.in.Entity.User;
import com.tms.in.Repository.ProjectRepository;
import com.tms.in.Repository.TaskRepository;
import com.tms.in.Repository.UserRepository;
import com.tms.in.response.ErrorResponse;
import com.tms.in.response.SuccessResponse;
 
@RestController
@RequestMapping(value="/api/tasks")
public class TaskController {
	public TaskRepository taskRepository;
	@Autowired
	public UserRepository userRepository;
	@Autowired
	public ProjectRepository projectRepository;

	   @Autowired		
		public TaskController(TaskRepository taskRepository) {
			super();
			this.taskRepository = taskRepository;
		}

		@GetMapping(value="/alltask")          //Made by me
		public List<Task> getAllTask () {
			return taskRepository.findAll();
		}
		@GetMapping(value="/{taskid}")                             //Made by me
		public ResponseEntity<Task> findByTaskId(@PathVariable ("taskid") Integer taskid){
		    Optional<Task> opt = taskRepository.findById(taskid);
		    return new ResponseEntity<Task>(opt.get(),HttpStatus.OK);
		}
		
		
		@GetMapping(value="/priority/{priority}/status/{status}")
		public List<Task> getTasksByPriorityAndStatus(@PathVariable String priority, @PathVariable String status) {
	        return taskRepository.findByPriorityAndStatus(priority, status);
	    }
 
		@GetMapping(value="/due-soon")
		public Object[] getTaskDueSoon() {
			return taskRepository.getTaskDueSoon();
		}
		
		@GetMapping(value ="/category/{categoryId}")
		public List<Task> getTaskByCategory(@PathVariable int categoryId) {
			return taskRepository.getTaskByCategory(categoryId);
			
		}
		
		
		
		@PostMapping(value="/post/{project_id}/{user_id}")
	    public ResponseEntity<Task> createTask(@PathVariable int project_id,@PathVariable int user_id,@RequestBody Task task) {   
			User user=userRepository.findById(user_id).get();
			task.setUser(user);
	      
			Project project=projectRepository.findById(project_id).get();
			task.setProject(project);
			 Task savedTask = taskRepository.save(task);
		        return new ResponseEntity<>(savedTask, HttpStatus.CREATED);
		    }
	        
		
		@PutMapping(value="/update")
	    public ResponseEntity<?> updateTask1(@RequestBody Task task) {
			// Retrieve the existing task from the database
		    Optional<Task> optionalTask = taskRepository.findById(task.getTaskid());
		    if (!optionalTask.isPresent()) {
		        return ResponseEntity.notFound().build();
		    }

		    Task existingTask = optionalTask.get();

		    // Update the properties of the existing task
		    existingTask.setTaskname(task.getTaskname());
		    existingTask.setDescription(task.getDescription());
		    existingTask.setDue_date(task.getDue_date());
		    existingTask.setPriority(task.getPriority());
		    existingTask.setStatus(task.getStatus());

		    // Retrieve the user and project objects from the repository
		    User user = userRepository.findById(existingTask.getUser().getUserId()).orElse(null);
		    Project project = projectRepository.findById(existingTask.getProject().getProject_id()).orElse(null);
		    
		    // Set the user and project references in the existing task
		    existingTask.setUser(user);
		    existingTask.setProject(project);

		    // Save the updated task
		    Task savedTask = taskRepository.save(existingTask);

		    // Return the updated task with HTTP status 201 Created
		    return new ResponseEntity<>(savedTask, HttpStatus.CREATED);
	    }	  
		
		
		
		
		@PutMapping(value="/update/{taskid}")
	    public ResponseEntity<?> updateTask(@PathVariable int taskid, @RequestBody Task updatedTask) {
	        if (!taskRepository.existsById(taskid)) {
	            return ResponseEntity.status(HttpStatus.NOT_FOUND)
	                    .body(new ErrorResponse("UPDATEFAILS", "Task doesn't exist"));
	        }	       
	        updatedTask.setTaskId(taskid);	       
	        taskRepository.save(updatedTask); 
	        return ResponseEntity.ok(new SuccessResponse("UPDATESUCCESS", "Task updated successfully"));
	    }
		
		@PostMapping(value="/post")
	    public ResponseEntity<Task> createComment(@RequestBody Task task) {
			User user=userRepository.findById(1).get();
			task.setUser(user);
	      
			Project project=projectRepository.findById(1).get();
			task.setProject(project);
	        Task savedTask = taskRepository.save(task);
	        return new ResponseEntity<>(savedTask, HttpStatus.CREATED);
	    }
			
}