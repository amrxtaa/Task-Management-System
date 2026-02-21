//package com.tms.in.Controller;
//
//import java.time.LocalDateTime;
//import java.util.List;
//
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.PutMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
// 
//import com.tms.in.Entity.Comment;
//import com.tms.in.Entity.Task;
//import com.tms.in.Entity.User;
//import com.tms.in.Repository.CommentRepository;
//import com.tms.in.Repository.TaskRepository;
//import com.tms.in.Repository.UserRepository;
//
//import com.tms.in.response.ErrorResponse;
//import com.tms.in.response.SuccessResponse;
//
//
//
//@RestController
//@RequestMapping(value="/api/comments")
//public class CommentController {
//	
//	
//	public CommentRepository commentRepository;
//	@Autowired
//	public TaskRepository taskRepository;
//	@Autowired
//	public UserRepository userRepository;
//
//	
//
//	   @Autowired		
//		public CommentController(CommentRepository commentRepository) {
//			super();
//			this.commentRepository = commentRepository;
//		}
//
//	   
//		@GetMapping(value="/all")
//		public List<Comment> getAllTask () {
//			return commentRepository.findAll();
//		}
//		@GetMapping(value="{commentId}")
//		public List<Comment> findByCommentId(@PathVariable int commentId){
//			return commentRepository.findByCommentId(commentId);
//		}
//
//		@PostMapping(value="/post/{taskid}/{user_id}")
//	    public ResponseEntity<Comment> createComment(@PathVariable int taskid,@PathVariable int user_id,@RequestBody Comment comment) {   
//			User user=userRepository.findById(user_id).get();
//			comment.setUser(user);
//	      
//			Task task=taskRepository.findById(taskid).get();
//			comment.setTask(task);
//			 // Set createdAt to current LocalDateTime
//			 comment.setCreatedAt(LocalDateTime.now());	       
//	        Comment savedComment = commentRepository.save(comment);
//	        return new ResponseEntity<>(savedComment, HttpStatus.CREATED);
//	    }
//		
//		@PutMapping(value="/update/{commentId}")
//	    public ResponseEntity<?> updateComment(@PathVariable int commentId, @RequestBody Comment updatedComment) {
//	        if (!commentRepository.existsById(commentId)) {
//	            return ResponseEntity.status(HttpStatus.NOT_FOUND)
//	                    .body(new ErrorResponse("UPDATEFAILS", "Comment doesn't exist"));
//	        }
// 
//	        // Updating the comment details
//	        updatedComment.setCommentId(commentId);
//	        updatedComment.setCreatedAt(LocalDateTime.now());
//	        commentRepository.save(updatedComment);
// 
//	        return ResponseEntity.ok(new SuccessResponse("UPDATESUCCESS", "Comment updated successfully"));
//	   }
//		
//
//		
//		
//		
//		
//
//	    
//		
//
//		
//		
//		
//
//}   
