package com.employee.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.employee.model.dto.EmpDto;
import com.employee.service.EmpService;

@RestController
@RequestMapping("/employee")
public class EmployeeController {
	
	@Autowired
	private EmpService empService;
	
	
	@PostMapping("/saveEmp")
	public ResponseEntity<?> saveEmployee(@RequestBody EmpDto empDto) {
	     EmpDto reposne=empService.saveEmp(empDto);
		return new ResponseEntity<>(reposne, HttpStatus.CREATED );
		}
	
	
	@PutMapping("/update/{id}")
	ResponseEntity<?> updateEmp(@RequestBody EmpDto empDto, @PathVariable Long id) {
		EmpDto respons= empService.updateEmp(id, empDto);
		return new  ResponseEntity<>(respons, HttpStatus.OK);
		
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<?> deleteEmp(@PathVariable Long id) {
		empService.deleteEmp(id);
		return new  ResponseEntity<>("Emp Deleted", HttpStatus.OK);
		
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<?> getEmpByid(@PathVariable Long id) {
		EmpDto reponse=  empService.getSingleEmp(id);
		return new ResponseEntity<>(reponse, HttpStatus.OK);
		
	}
	
	@GetMapping("/allEmp")
	public ResponseEntity<Iterable<EmpDto>> getAllEmps() {
		Iterable<EmpDto> response= empService.getAllEmp();
		return new ResponseEntity<>(response, HttpStatus.OK);
	}
	
	
	

}
