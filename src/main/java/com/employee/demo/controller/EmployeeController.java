package com.employee.demo.controller;

import java.util.List;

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

import com.employee.demo.entity.Employee;
import com.employee.demo.service.EmployeeServiceImpl;

import lombok.val;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

	@Autowired
	EmployeeServiceImpl employeeServiceImpl;
	
	@GetMapping("/sayHello")
	public String sayHello() {
		return "<html><body><h2>Hello, Good Evening</h2></body></html>";
	}
	
	@GetMapping("/listEmployees")
	public ResponseEntity<List<Employee>> getEmployees(){
		
		List<Employee> lstEmps = employeeServiceImpl.getAllEmployees();
		return new ResponseEntity<>(lstEmps,HttpStatus.OK);
	}
	
	@GetMapping("/employee/{id}")
	public ResponseEntity<Employee> getEmployeeById(@PathVariable Long id){
		
		Employee employee = employeeServiceImpl.getEmployeeById(id);
		return new ResponseEntity<>(employee, HttpStatus.OK);
		
	}
	@PutMapping("/updateEmployee/{id}")
	public ResponseEntity<Employee> updateEmployeeById(@RequestBody Employee employee, @PathVariable Long id){
		
		Employee updateEmployee = employeeServiceImpl.updateEmployee(employee, id);
		return new ResponseEntity<>(updateEmployee,HttpStatus.OK);
	}
	
	@DeleteMapping("/deleteEmployee/{id}")
	public void deleteEmployeeById(@PathVariable Long id){
		employeeServiceImpl.deleteEmployee(id);
	}
	
	@PostMapping("/createEmployee")
	public Employee createEmployee(@RequestBody Employee employee) {
		return employeeServiceImpl.createEmployee(employee);
	}

}
