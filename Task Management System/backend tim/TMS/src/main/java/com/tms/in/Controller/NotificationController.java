package com.tms.in.Controller;



import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tms.in.Entity.Category;
import com.tms.in.Entity.Notification;
import com.tms.in.Repository.NotificationRepository;
import com.tms.in.response.ErrorResponse;
import com.tms.in.response.SuccessResponse;


@RestController
@RequestMapping(value="/api/notifications")
public class NotificationController {
	
	private static final String HttpsStatus = null;
	public NotificationRepository notificationRepository;
	@Autowired
	public NotificationController(NotificationRepository notificationRepository)
	{
		super();
		this.notificationRepository=notificationRepository;
		
	}

	
	@GetMapping(value="/all")
	public List<Notification> getAllNotification(){
		return notificationRepository.findAll();
	}
	
	@GetMapping(value="/{notificationId}")
	public Optional<Notification> getNotifyById(@PathVariable Integer notificationId) {
		  Optional<Notification> notify = notificationRepository.findById(notificationId);
		  return notify;
	}
	
	 @PostMapping("/post")
	    public ResponseEntity<Object> addCategory(@RequestBody Notification notification) {
	        if (notificationRepository.existsByNotificationId(notification.getNotificationId())) {
	            return ResponseEntity.status(HttpStatus.CONFLICT)
	                    .body(new ErrorResponse("ADDFAILS", "Notification already exists"));
	        } else {
	            Notification savedCategory = notificationRepository.save(notification);
	            return ResponseEntity.status(HttpStatus.CREATED)
	                    .body(new SuccessResponse("POSTSUCCESS", "Notification added successfully"));
	        }
	        
	    }
	

}
//