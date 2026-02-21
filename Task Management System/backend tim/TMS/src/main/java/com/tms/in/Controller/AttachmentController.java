package com.tms.in.Controller;
import java.util.List;
import java.util.Optional;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.tms.in.Entity.Attachment;
import com.tms.in.Repository.AttachmentRepository;
@RestController
@RequestMapping(value = "/api/attachments")
public class AttachmentController {
	private AttachmentRepository attachmentRepository;
	@Autowired
	public AttachmentController(AttachmentRepository  attachmentRepository) {
		super();
		this.attachmentRepository = attachmentRepository;
	}
	@GetMapping(value="/all")
	public List<Attachment> getAttachmentName(){ 
		return attachmentRepository.findAll();
	}
	@GetMapping(value="/{attachmentid}")
 
    public Attachment findattachmentbyId(@PathVariable("attachmentid") int AttachmentID){
 
        return  attachmentRepository.findById(AttachmentID).orElse(null);
 
    }
	@PutMapping("/update/{attachmentid}")
	public ResponseEntity<Attachment> updateAttachment(@PathVariable int attachmentid,@RequestBody Attachment updatedAttachment){
		Optional<Attachment> optionalAttachment=attachmentRepository.findById(attachmentid);
		if(!optionalAttachment.isPresent()) {
			return ResponseEntity.notFound().build();
		}
		Attachment existingAttachment=optionalAttachment.get();
		existingAttachment.setAttachmentID(updatedAttachment.getAttachmentID());
		existingAttachment.setFileName(updatedAttachment.getFileName());
		existingAttachment.setFilepath(updatedAttachment.getFilepath());
		Attachment updatedExistingAttachment=attachmentRepository.save(existingAttachment);
		return ResponseEntity.ok(updatedExistingAttachment);
	}
	@PostMapping(value="/post")
	private ResponseEntity<Attachment> createAttachment(@RequestBody Attachment attachment){
		Attachment createAttachment=attachmentRepository.save(attachment);
		return ResponseEntity.status(HttpStatus.CREATED).body(createAttachment);
	}

}