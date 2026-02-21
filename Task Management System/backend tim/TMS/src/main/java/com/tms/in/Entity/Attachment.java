package com.tms.in.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Entity
@Table(name="attachment")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Attachment {
    @Id
    private int AttachmentID;
	@Column
    private String FileName;
    @Column
    private String Filepath;
}

//

