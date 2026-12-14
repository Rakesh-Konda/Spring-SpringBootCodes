<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import = "java.util.*" %>
<%@ page import = "com.model.Employee" %>
<!DOCTYPE html>
<html>
	<head>
	    <meta charset="UTF-8">
	    <meta name="viewport" content="width=device-width, initial-scale=1.0">
	    <meta name="description" content="Employee Management System">
	    <meta name="keywords" content="JSP, Java, Employee, Management">
	    <meta name="author" content="Your Name">

	    <!-- SEO -->
	    <meta name="robots" content="index, follow">

	    <!-- Browser Compatibility -->
	    <meta http-equiv="X-UA-Compatible" content="IE=edge">

	    <title>Employee Data</title>
	</head>

<body>
	
	<h1 style="color: blue; text-align: center;">Employees Data</h1>
	
<a href="addEmp">Add New Employee</a>	<br>
	
<table border="1">
	
	<tr>
		
		<th>EmployeeId</th>
		<th>EmployeeAge</th>
		<th>EmployeeDepartment</th>
		<th>EmployeeIdEmail</th>
		<th>EmployeeName</th>
		<th>EmployeeSalary</th>
		<th>Actions</th>
	</tr>
	
	<% 
	  List<Employee> empList= (List<Employee>)request.getAttribute("empList");
				
		for (Employee emp : empList){
			
			

	%>

	<tr>
		<td> <%= emp.getEmployeeId()  %> </td>
		<td><%= emp.getEmployeeAge()  %> </td>
		<td><%= emp.getEmployeeDepartment()   %> </td>
		<td><%= emp.getEmployeeEmail() %> </td>
		<td><%= emp.getEmployeeName() %> </td>
		<td><%= emp.getEmployeeSalary() %> </td>
		<td><a href="employee/delete/<%= emp.getEmployeeId()%> ">Delete</a> | <a href="employee/update/<%= emp.getEmployeeId()%> ">Update</a></td>
		
	</tr>

	<%  }%>

	
</table>

</body>
</html>
