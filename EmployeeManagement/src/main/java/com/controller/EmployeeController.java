package com.controller;

import com.dao.EmployeeDao;
import java.util.List;

import org.apache.tomcat.util.log.UserDataHelper.Mode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.model.Employee;
import com.service.EmployeeService;

import jakarta.servlet.http.HttpServletRequest;

@Controller
public class EmployeeController {
	
	private final EmployeeDao employeeDao;
	@Autowired
	EmployeeService employeeService;

	EmployeeController(EmployeeDao employeeDao) {
		this.employeeDao = employeeDao;
	}

	
	@GetMapping("/employees")
	public String employeeData(Model model) {
		
		List<Employee> allEmployees = employeeService.getAllEmployees();
		
		model.addAttribute("empList", allEmployees);
		return "employees";
	}
	
	@GetMapping("/employee/delete/{Id}")
	public String deleteEmployee(@PathVariable("Id") int Id, Model model) {
		
		employeeService.deleteEmployee(Id);
				
		return "redirect:/ftp/employees";
		
	}
	
	@GetMapping("/employee/update/{Id}")
	public String updateEmployee( @PathVariable("Id") int id, Model model) {
		
		Employee employee = employeeService.getEmployee(id);
		
		System.out.println(employee);
		

		model.addAttribute("employee",employee);
		
		return "update-emp";
		
		
	}
	
	@PostMapping("/updateEmp")
	public String updatingEmployee(HttpServletRequest request) {
		
		int EmpId = Integer.parseInt(request.getParameter("empId"));
		int EmpAge = Integer.parseInt(request.getParameter("empAge"));
		String Empdept = request.getParameter("empDep");
		String EmpEmail = request.getParameter("empEmail");
		String EmpName = request.getParameter("empName");
		int EmpSal = Integer.parseInt(request.getParameter("empSal"));
		
		Employee emp = new Employee(EmpId ,EmpName, EmpSal, Empdept, EmpEmail, EmpAge);
		
		employeeService.updateEmployee(emp);
		
		return "redirect:/ftp/employees";
		
	}
	
	
	@GetMapping("/addEmp")
	public String addEmployee() {
		return "save-employee";
	}
	
	@PostMapping("/saveEmp")
	public String saveEmployee(HttpServletRequest request, Model model) {
		
		//int EmpId = Integer.parseInt(request.getParameter("empId"));
		int EmpAge = Integer.parseInt(request.getParameter("empAge"));
		String Empdept = request.getParameter("empDep");
		String EmpEmail = request.getParameter("empEmail");
		String EmpName = request.getParameter("empName");
		int EmpSal = Integer.parseInt(request.getParameter("empSal"));
		
		Employee emp = new Employee(EmpName, EmpSal, Empdept, EmpEmail, EmpAge);
		
		employeeService.saveEmployee(emp);
		
		return "redirect:/ftp/employees";

	}

}
