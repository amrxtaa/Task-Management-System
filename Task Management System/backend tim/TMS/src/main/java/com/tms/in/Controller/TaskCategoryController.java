package com.tms.in.Controller;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.tms.in.Entity.TaskCategory;
import com.tms.in.Entity.Category;
import com.tms.in.Entity.Task;
import com.tms.in.Repository.CategoryRepository;
import com.tms.in.Repository.TaskCategoryRepository;
import com.tms.in.Repository.TaskRepository;



@RestController
@RequestMapping(value="/api/taskcategories")
public class TaskCategoryController {
	
	public TaskCategoryRepository taskCategoryRepository;
	public  TaskRepository taskRepository;
    public  CategoryRepository categoryRepository;
	
@Autowired
    public TaskCategoryController(TaskCategoryRepository taskCategoryRepository) {
	super();
        this.taskCategoryRepository = taskCategoryRepository;
}

@GetMapping("/task/{taskId}")
public List<Category> getTaskCategoryByTaskId(@PathVariable int taskId) {
List<Category> category = taskCategoryRepository.findCategoryofaTaskByTaskId(taskId);
return category;
}
@GetMapping("/by-category/{categoryId}")
public List<Task> getAllTasksByCategoryId(@PathVariable int categoryId) {
    List<Task> task = taskCategoryRepository.findAllTasksByCategoryId(categoryId);
    return task;
}
	
@GetMapping(value = "/all")
public List<TaskCategory> getAllTaskCategory(){
	          
	   return taskCategoryRepository.findAll();     
}


}

//

