package com.tms.in.Controller;


import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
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

import com.tms.in.Entity.Category;
import com.tms.in.Repository.CategoryRepository;
import com.tms.in.Repository.TaskCategoryRepository;
import com.tms.in.Repository.TaskRepository;
import com.tms.in.response.ErrorResponse;
import com.tms.in.response.SuccessResponse;


@RestController
@RequestMapping(value="/api/categories")
public class CategoryController {


     @Autowired
     private TaskCategoryRepository taskCategoryRepository;
	 @Autowired
	 private CategoryRepository categoryRepository;
	

	 @GetMapping(value ="/all")
	 public List<Category> getAllCategory(){
		 return categoryRepository.findAll();
	 }
	
	 @GetMapping(value="/{categoryId}")
	 public Optional<Category> getCategoryById(@PathVariable int categoryId) {
		  Optional<Category> notify = categoryRepository.findById(categoryId);
		  return notify;
	}

	 
	 
	 @GetMapping("/task-count")
	    public List<Map<String, String>> getCategoriesWithTaskCount() {
	        List<Object[]> categoryTaskCount = taskCategoryRepository.countTasksByCategory();
	        
	        return categoryTaskCount.stream()
	                .map(array -> {
	                    String categoryName = (String) array[0];
	                    Long taskCount = (Long) array[1];
	                    Map<String, String> categoryWithCount = new HashMap<>();
	                   
	                    categoryWithCount.put("categoryName", categoryName);
	                    categoryWithCount.put("taskCount", String.valueOf(taskCount)); // Convert Long to String
	                    
	                    return categoryWithCount;
	                })
	                .collect(Collectors.toList());
	    }
	 
	 
//	 @PostMapping("/post")
//	    public ResponseEntity<Category> addCategory(@RequestBody Category category) {
//	        Category savedCategory = categoryRepository.save(category);
//	        return new ResponseEntity<>(savedCategory, HttpStatus.CREATED);
//	    }
//	 
	 
	 @PostMapping("/post")
	    public ResponseEntity<Object> addCategory(@RequestBody Category category) {
	        if (categoryRepository.existsByCategoryId(category.getCategoryId())) {
	            // Category already exists, return error response
	            return ResponseEntity.status(HttpStatus.CONFLICT)
	                    .body(new ErrorResponse("ADDFAILS", "Category already exists"));
	        } else {
	            // Save the category and return success response
	            Category savedCategory = categoryRepository.save(category);
	            return ResponseEntity.status(HttpStatus.CREATED)
	                    .body(new SuccessResponse("POSTSUCCESS", "Category added successfully"));
	        }
	        
	    }
	 
	 
	 @PutMapping("/update/{categoryId}")
	    public ResponseEntity<?> updateCategory(@PathVariable int categoryId, @RequestBody Category updatedCategory) {
	        if (!categoryRepository.existsById(categoryId)) {
	            return ResponseEntity.status(HttpStatus.NOT_FOUND)
	                    .body(new ErrorResponse("UPDATEFAILS", "Category doesn't exist"));
	        }

	        // Updating the category details
	        updatedCategory.setCategoryId(categoryId);
	        categoryRepository.save(updatedCategory);

	        return ResponseEntity.ok(new SuccessResponse("UPDATESUCCESS", "Category updated successfully"));
	    }
	 //byteja
//
}