package com.frontendtms.in.controller;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List; 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import com.frontendtms.in.entity.Task;
import com.frontendtms.in.service.TaskFrService;
	 
	@Controller
	public class TaskFrontController {
	    @Autowired
	    private TaskFrService taskFrService;
	 
	    @GetMapping("/Tasks")
	    public String showTasks(Model model) {
	        List<Task> tasks = taskFrService.getAllTask();
	        if (tasks == null) {
	            tasks= new ArrayList<>();
	        }
	        model.addAttribute("tasks", tasks);
	        return "task1"; // Assuming you have a Thymeleaf template named "task1.html"
	    }	    

		@GetMapping("/insert")
		public String showInsertedTasks(Model model) {
		    return "TaskInsert"; // This will return index.html Thymeleaf template
		}
		
	    @PostMapping("/add")
	    public String submitTask(Task task, RedirectAttributes redirectAttributes) {
	        // Save the submitted task to the database
	    	taskFrService.saveTask(task);
	 
	        // Redirect to the Tasks page after form submission
	        redirectAttributes.addFlashAttribute("successMessage", "Task submitted successfully.");
	        return "redirect:/Tasks";
	     }
	   
		@GetMapping("/update/{taskid}")
		public String showUpdatedTask(@PathVariable String taskid, Model model) {
			Task task = taskFrService.findById(taskid);
			if (task == null) {
				task= new Task();
			}
			    
			model.addAttribute("task", task);
			return "TaskUpdate"; // Assuming you have a Thymeleaf template named "task1.html"
		}
		   
		@PostMapping("/update")
		public String updateTask(Task task, RedirectAttributes redirectAttributes) {
			// Logic to update the task
			taskFrService.updateTask(task);
				 
			// Redirect to the Tasks page after form submission
			redirectAttributes.addFlashAttribute("successMessage", "Task submitted successfully.");
			return "redirect:/Tasks";
		}
}

		
		
		
		
	  
	 

