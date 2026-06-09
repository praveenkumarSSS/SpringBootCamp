package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Employee;
import com.example.demo.service.EmployeeService;

@RestController
public class EmployeeController {

	
	@Autowired
	EmployeeService service;
	
	@PostMapping("/emp")
	public Employee save(@RequestBody Employee emp)
	{
		
		return service.addEmp(emp);
	}
	@GetMapping("/emp")
	public List<Employee> getAll()
	{
		return service.getAll();
	}
	
	@GetMapping("/emp/{id}")
	public Employee getById(@PathVariable int id)
	{
		return service.getEmployee(id);
	}
	
	@PutMapping("emp/{id}")
	public Employee updateEmp(@PathVariable int id,@RequestBody Employee emp)
	{
		return service.updateEmp(id, emp);
	}
	
	@DeleteMapping("/emp/{id}")
	public void deleteEmp(@PathVariable int id)
	{
		 service.deleteEmp(id);
	}
}
