package com.employee.model.dto;

public class EmpDto {
	
	private Long id;
	private String empName;
	private String empEmail;
	private String empCoe;
	private String companyName;
	
	/*{
    "empName":"Sonu",
    "empEmail":"Sky123@gmail.com",
    "empCoe":"123",
    "companyName":"TCS"
}*/
	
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
	public EmpDto(Long id, String empName, String empEmail, String empCoe, String companyName) {
		super();
		this.id = id;
		this.empName = empName;
		this.empEmail = empEmail;
		this.empCoe = empCoe;
		this.companyName = companyName;
	}
	
	public EmpDto() {
	}

}
