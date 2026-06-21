package com.employee.model.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "employees")
public class Employee {
	
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String empName;
	private String empEmail;
	private String empCoe;
	private String companyName;
	
	public Employee() {
	}
	
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getEmpName() {
		return empName;
	}
	public void setEmpName(String empName) {
		this.empName = empName;
	}
	public String getEmpEmail() {
		return empEmail;
	}
	public void setEmpEmail(String empEmail) {
		this.empEmail = empEmail;
	}
	public String getEmpCoe() {
		return empCoe;
	}
	public void setEmpCoe(String empCoe) {
		this.empCoe = empCoe;
	}
	public String getCompanyName() {
		return companyName;
	}
	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}
	public Employee(Long id, String empName, String empEmail, String empCoe, String companyName) {
		
	
		super();
		this.id = id;
		this.empName = empName;
		this.empEmail = empEmail;
		this.empCoe = empCoe;
		this.companyName = companyName;
	}
	
	
	

}
