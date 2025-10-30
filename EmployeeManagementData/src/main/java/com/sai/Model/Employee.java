package com.sai.Model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data //is used to create automatic getters and setters methods 
@Entity // For creation of table 
@Table(name="emp_info")
public class Employee {
	@Id
	@Column(name="eid")
	private int empId;
	private String empName;
	private int empSal;
	private String empDesgn;
}
