package com.employee.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.employee.model.dto.EmpDto;
import com.employee.model.entity.Employee;

public interface EmplRepository extends JpaRepository<Employee, Long>{

}
