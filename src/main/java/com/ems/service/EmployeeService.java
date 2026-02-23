package com.ems.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ems.model.Employee;
import com.ems.repository.EmployeeRepository;

@Service
public class EmployeeService {

	@Autowired
	EmployeeRepository empRepository;
	
	public Employee save(Employee emp) {
		return empRepository.save(emp);
		
	}
	
	public List<Employee> emplDetails() {
		return empRepository.findAll();
		
	}
}
