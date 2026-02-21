
package com.tms.in.Entity;

import java.sql.Date;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name="notification")
public class Notification {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int notificationId;
	@Column
	private String text;
	@Column
	private Date createdAt;
	//@Column
	@Column(insertable=false, updatable=false)
	private int userId;
	@ManyToOne
	@JoinColumn(name="userId")
	private User user;
	//
}

