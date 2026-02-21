package com.frontendtms.in.service;
	
import java.util.List;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import com.frontendtms.in.entity.Task;	 
	
	@Service
	public class TaskFrService {
		 @Autowired
		 private RestTemplate restTemplate;
	 
		 public List<Task> getAllTask() {
	        ResponseEntity<List<Task>> response = restTemplate.exchange(
	                "http://localhost:9123/api/tasks/alltask",
	                HttpMethod.GET,
	                null,
	                new ParameterizedTypeReference<List<Task>>() {});
 
	        return response.getBody();
		 }	 
		 
		 public Task getTaskById(int id) {
	        String url = "http://localhost:9123/api/tasks/" + id;
	        return restTemplate.getForObject(url, Task.class);
	    }		 
		 
		 public Task saveTask(Task task) {
	        ResponseEntity<Task> response = restTemplate.postForEntity(
	                "http://localhost:9123/api/tasks/post",
	                task,
	                Task.class);
	 
	        return response.getBody();
	    }

		public Task findById(String taskid) {
			Integer id = Integer.parseInt(taskid);
			ResponseEntity<Task> response = restTemplate.exchange(
	                "http://localhost:9123/api/tasks/"+id,
	                HttpMethod.GET,
	                null,
	                Task.class);
 
	        return response.getBody();
		}
		
		public void updateTask(Task task) {
			 HttpHeaders headers = new HttpHeaders();
			 headers.set("Content-Type", "application/json");
			 HttpEntity<Task> requestEntity = new HttpEntity<>(task, headers);
		        ResponseEntity<Void> response = restTemplate.exchange(
		        		"http://localhost:9123/api/tasks/update", 
		        		HttpMethod.PUT, 
		        		requestEntity, 
		        		Void.class);
		        // Check the response status if needed
		        if (response.getStatusCode().is2xxSuccessful()) {
		            System.out.println("Task updated successfully");
		        } else {
		            System.out.println("Failed to update Task");
		        }
		    }
	}
