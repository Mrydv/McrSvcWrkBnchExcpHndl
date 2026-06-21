package com.employee.service;

import java.util.List;

import com.employee.model.dto.EmpDto;

public interface EmpService {
	
	EmpDto saveEmp(EmpDto empDto);
	EmpDto updateEmp(Long id,EmpDto empDto);
	void deleteEmp(Long id);
	EmpDto getSingleEmp(Long id);
	List<EmpDto> getAllEmp();

}
