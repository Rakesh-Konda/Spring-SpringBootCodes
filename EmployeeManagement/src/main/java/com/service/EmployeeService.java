package com.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.dao.EmployeeDao;
import com.model.Employee;

@Service
public class EmployeeService {
	
	@Autowired
	EmployeeDao employeeDao;

	@Transactional
	public void saveEmployee(Employee emp) {
		
		employeeDao.saveEmployee(emp);
		
	}

	@Transactional
	public List<Employee> getAllEmployees() {
		List<Employee> allEmployees = employeeDao.getAllEmployees();
		//System.out.println(allEmployees +"coming");
		return allEmployees;
		
	}

	@Transactional
	public void deleteEmployee(int id) {
		
		
		Employee emp = new Employee(id, "", 0, "", "", 0);
		
		employeeDao.deleteEmployee(emp);
		
	}

	@Transactional
	public Employee getEmployee(int id) {
		return employeeDao.getEmployee(id);
	}
	
	
	@Transactional
	public void updateEmployee(Employee emp) {
		
		employeeDao.updateEmployee(emp);
		
	}

}
