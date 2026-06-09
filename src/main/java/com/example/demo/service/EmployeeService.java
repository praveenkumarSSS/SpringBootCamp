package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Employee;
import com.example.demo.repository.EmployeeRepository;

@Service
public class EmployeeService {

	@Autowired
	EmployeeRepository repo;
	
	
	
	
	public Employee addEmp(Employee emp)
	{
return repo.save(emp);

		
	}
	
	public Employee getEmployee(int id)
	{
		return repo.findById(id).get();
	}
	

	public List<Employee> getAll()
	{
return repo.findAll();
		
	}
	
	public Employee updateEmp(int id, Employee empl)
	{
		
		Employee emp=repo.findById(id).get();
		
		emp.setId(empl.getId());
		emp.setName(empl.getName());
		emp.setEmail(emp.getEmail());
				
		return repo.save(empl);
		
		
	}
	
	public void deleteEmp(int id)
	{
		System.out.println("deleting the record");
		System.out.println("it should delete");
		repo.deleteById(id);
	}
	
}
