package com.employee.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.employee.demo.entity.Employee;
import com.employee.demo.repo.EmployeeRepository;

@Service
public class EmployeeServiceImpl implements EmployeeService {

	
	@Autowired
	EmployeeRepository employeeRepository;

	public List<Employee> getAllEmployees(){
		return employeeRepository.findAll();
	}

	public Employee getEmployeeById(Long id) {
		return employeeRepository.findById(id).orElseThrow(()->new RuntimeException("Employee does not exist with Id " + id));
	}
	
	public Employee updateEmployee(Employee employee, Long id) {
		return employeeRepository.save(employee);
		
	}
	
	public void deleteEmployee(Long id) {
		employeeRepository.deleteById(id);
		
	}
	
	public Employee createEmployee(Employee employee) {
		return employeeRepository.save(employee);
	}
}
