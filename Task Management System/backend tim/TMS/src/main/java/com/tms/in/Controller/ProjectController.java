package com.tms.in.Controller;

import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.tms.in.Entity.Project;
import com.tms.in.Entity.UserRole;

import com.tms.in.Repository.ProjectRepository;
import com.tms.in.Repository.UserRoleRepository;
import com.tms.in.Repository.UserRolesRepository;


@RestController
@RequestMapping(value = "/api/projects")
public class ProjectController {
	
	public ProjectRepository projectRepository;

	@Autowired
	public ProjectController(ProjectRepository projectRepository) {
		super();
		this.projectRepository = projectRepository;
	}
	
	@GetMapping(value="/allProjects")
	public List<Project> getAllProjects(){
		  return projectRepository.findAll();
		  
	}	
	
	@GetMapping(value="/ongoing")
	public List<Project> getOngoingProjects(){
		  return projectRepository.findByEndDateIsNotNull();
		  
	}
	
	@GetMapping(value = "/date-range/{startDate}/{endDate}")
	public List<Project> getProjectByDateRange(@PathVariable("startDate") @DateTimeFormat(pattern="yyyy-mm-dd") Date startDate, @PathVariable("endDate") @DateTimeFormat(pattern="yyyy-mm-dd") Date endDate){
		return projectRepository.findByStartDateBetween(startDate, endDate);
	}
	

	@GetMapping("/user-role/{roleName}")
    public List<Project> getProjectsByRole(@PathVariable String roleName) {
        return projectRepository.findByRoleName(roleName);

	}
	
	@GetMapping("/Status/{Status}")
	public ResponseEntity<List<Project>> getProjectByStatus(@PathVariable String Status){
		List<Project> projects = projectRepository.findProjectsByStatus(Status);
		if(projects.isEmpty()) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		return new ResponseEntity<>(projects, HttpStatus.OK);
	}
	

	
	@GetMapping("/high-priority-tasks")
	public List<Project> getProjectsWithHighPriorityTasks(){
		return projectRepository.getProjectsWithHighPriorityTasks();
	}
	
	
	@PutMapping("/update/{project_id}")
    public Project updateProjectDetails(@PathVariable int projectId, @RequestBody Project updatedProject) {
        Optional<Project> projectOptional = projectRepository.findById(projectId);
        Project existingProject = projectOptional.get();
        existingProject.setProjectName(updatedProject.getProjectName());
        existingProject.setDescription(updatedProject.getDescription());
        existingProject.setStartDate(updatedProject.getStartDate());
        existingProject.setEndDate(updatedProject.getEndDate());
        
        Project savedProject = projectRepository.save(existingProject);
        return savedProject;
   }
	@GetMapping(value="/{project_id}")
	public Project getProjectById(@PathVariable("project_id") int project_id){
		  return projectRepository.findById(project_id).orElse(null);	  
	}
	
   @PostMapping("/post")
   public Project createProject(@RequestBody Project newProject) {
	   Project savedProject = projectRepository.save(newProject);
	   return savedProject;
   }
}