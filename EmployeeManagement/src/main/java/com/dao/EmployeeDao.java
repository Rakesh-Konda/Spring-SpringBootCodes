package com.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.SelectionQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.model.Employee;

@Repository
public class EmployeeDao {

	@Autowired
	SessionFactory sessionFactory;
	
	public void saveEmployee(Employee emp) {
		
	Session session = sessionFactory.getCurrentSession();
	session.persist(emp);
		
	}

	public List<Employee> getAllEmployees() {
		
		Session session = sessionFactory.getCurrentSession();
		
		List<Employee> empList = (List<Employee>) session.createSelectionQuery("from Employee", Employee.class).getResultList();
		
		return empList;
		
	}

	public void deleteEmployee(Employee emp) {
		
		Session session = sessionFactory.getCurrentSession();
		
		session.remove(emp);
		
	}

	public Employee getEmployee(int id) {
		
		Session session = sessionFactory.getCurrentSession();
		
		return session.find(Employee.class, id);
		
	}
	
	public void updateEmployee(Employee emp) {

		Session session = sessionFactory.getCurrentSession();
		session.merge(emp);
		
	}

	
}
