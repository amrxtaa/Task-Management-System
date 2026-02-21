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
import com.tms.in.Entity.UserRole;
import com.tms.in.Repository.UserRoleRepository;
@RestController
@RequestMapping(value = "/api/userroles")
public class UserRoleController {
 
	private UserRoleRepository userroleRepository;
	@Autowired
	public UserRoleController(UserRoleRepository  userroleRepository) {
		super();
		this.userroleRepository = userroleRepository;
	}
	@GetMapping(value="/all")
	public List<UserRole> getUserRoleName(){
		return userroleRepository.findAll();
	}
	@GetMapping(value="/{userRoleId}")
 
  public UserRole finduserrolebyId(@PathVariable("userRoleId") int userroleID){    
		return  userroleRepository.findById(userroleID).orElse(null);
	}
	@PutMapping("/update/{userRoleId}")
	public ResponseEntity<UserRole> updateUserRole(@PathVariable int userRoleId,@RequestBody UserRole updatedUserRole){
		Optional<UserRole> optionalUserRole=userroleRepository.findById(userRoleId);
		//Optional<UserRole> optionalUserRole=userroleRepository.findById(userRoleId);
		if(!optionalUserRole.isPresent()) {
			return ResponseEntity.notFound().build();
		}
		UserRole existingUserRole=optionalUserRole.get();
		existingUserRole.setUserRoleID(updatedUserRole.getUserRoleID());
		existingUserRole.setRoleName(updatedUserRole.getRoleName());
		UserRole updatedExistingUserRole=userroleRepository.save(existingUserRole);
		return ResponseEntity.ok(updatedExistingUserRole);
	}
	@PostMapping(value="/post")
	private ResponseEntity<UserRole> createHotel(@RequestBody UserRole userrole){
		UserRole createUserRole=userroleRepository.save(userrole);
		return ResponseEntity.status(HttpStatus.CREATED).body(createUserRole);
	}

 
}