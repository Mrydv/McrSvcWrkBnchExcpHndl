package com.employee.service.impl;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.employee.exception.ResouceNotFoundExceprion;
import com.employee.model.dto.EmpDto;
import com.employee.model.entity.Employee;
import com.employee.repository.EmplRepository;
import com.employee.service.EmpService;

@Service
public class EmpServiceImpl implements EmpService{

	@Autowired
	private  EmplRepository emplRepository;
	
	@Autowired
	private ModelMapper modelMapper;
	
	
	public EmpServiceImpl(EmplRepository emplRepository, ModelMapper modelMapper) {
		super();
		this.emplRepository = emplRepository;
		this.modelMapper = modelMapper;
	}

	@Override
	public EmpDto saveEmp(EmpDto empDto) {
		// TODO Auto-generated method stub
		if(empDto.getId()!=null) {
			throw new RuntimeException("Employee already exits");
		}
		Employee entity = modelMapper.map(empDto, Employee.class);
		Employee saveEmp= emplRepository.save(entity);
		return modelMapper.map(saveEmp, EmpDto.class);
		
	}

	@Override
	public EmpDto updateEmp(Long id, EmpDto empDto) {
		// TODO Auto-generated method stub
		if(id==null || empDto.getId()==null) {
			throw new RuntimeException("Please provide id");
		}
		emplRepository.findById(id).orElseThrow(() -> new ResouceNotFoundExceprion("Employee not found with id : " + id));
		Employee entity = modelMapper.map(empDto, Employee.class);
        Employee UpdateEmp = emplRepository.save(entity);
		return modelMapper.map(UpdateEmp, EmpDto.class);
	}

	@Override
	public void deleteEmp(Long id) {
		// TODO Auto-generated method stub
		emplRepository.findById(id).orElseThrow(() -> new ResouceNotFoundExceprion("Employee not found with id : " + id));
        emplRepository.deleteById(id);
		
		
	}

	@Override
	public EmpDto getSingleEmp(Long id) {
		// TODO Auto-generated method stub
		Employee emp=emplRepository.findById(id).orElseThrow(() -> new ResouceNotFoundExceprion("Employee not found with id : " + id));
        return modelMapper.map(emp, EmpDto.class);
	}

	@Override
	public List<EmpDto> getAllEmp() {
		// TODO Auto-generated method stub
		List<Employee> allemp= emplRepository.findAll();
		return allemp.stream().map(emp  ->modelMapper.map(emp, EmpDto.class)).toList();
		
	}

}
