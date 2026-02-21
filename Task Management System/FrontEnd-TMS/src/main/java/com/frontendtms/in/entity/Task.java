package com.frontendtms.in.entity;

	import java.sql.Date;		
	 
	public class Task {

		
		private int taskid;
		
		private String taskname;
		
		private String description;
		
		private Date due_date;
		
		private String priority;
		
		private String status;
		
		public Task() {
			super();
			// TODO Auto-generated constructor stub
		}

		public int getTaskid() {
			return taskid;
		}

		public void setTaskid(int taskid) {
			this.taskid = taskid;
		}

		public String getTaskname() {
			return taskname;
		}

		public void setTaskname(String taskname) {
			this.taskname = taskname;
		}
		
		public String getDescription() {
			return description;
		}

		public void setDescription(String description) {
			this.description = description;
		}
		
		public Date getDue_date() {
			return due_date;
		}

		public void setDue_date(Date due_date) {
			this.due_date = due_date;
		}
		
		public String getPriority() {
			return priority;
		}

		public void setPriority(String priority) {
			this.priority = priority;
		}

		public String getStatus() {
			return status;
		}

		public void setStatus(String status) {
			this.status = status;
		}

		public Task(int taskid, String taskname, String description, Date due_date, String priority, String status) {			
			super();
			this.taskid = taskid;
			this.taskname = taskname;
			this.description = description;
			this.due_date = due_date;
			this.priority = priority;
			this.status = status;
		}
			
	}



