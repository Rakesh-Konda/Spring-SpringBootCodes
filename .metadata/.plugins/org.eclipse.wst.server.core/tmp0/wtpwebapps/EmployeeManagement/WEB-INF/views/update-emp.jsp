<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>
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

	    <title>Updating Employees</title>
	</head>

<body>
	<h1>Update Employee</h1>>
<form action="${pageContext.request.contextPath}/ftp/updateEmp" method="post" >
	
	
	<input type="text" value="${employee.employeeId}" name="empId" placeholder="Enter emp id" hidden> <br><br>
	
	<label for="empAge">Enter Employee Age: </label>
	<input type="text" value="${employee.employeeAge}" name="empAge" placeholder="Enter emp Age"> <br><br>
	
	<label for="empDept">Enter Employee Dept: </label>
	<input type="text" value="${employee.employeeDepartment}" name="empDep" placeholder="Enter emp Dept"> <br><br>
	
	<label for="empEmail">Enter Employee Email: </label>
	<input type="text" value="${employee.employeeEmail}" name="empEmail" placeholder="Enter emp Email"> <br><br>
	
	<label for="empName">Enter Employee Name: </label>
	<input type="text" value="${employee.employeeName}" name="empName" placeholder="Enter emp name"> <br><br>

	<label for="empSal">Enter Employee Salary: </label>
	<input type="text" value="${employee.employeeSalary}" name="empSal" placeholder="Enter emp Salary"> <br><br>
	
	<input type="submit" value="Update"/>

	
</form>

</body>
</html>
