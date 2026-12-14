package com.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.SelectionQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import com.model.Admin;

@Repository
public class AdminDao {
	
	@Autowired
	SessionFactory sessionFactory;
	
	public Admin addCredentialsToDb(Admin admin) {
		
		return null;
		
	}
	
	
	
	public String singupAdmin(Admin admin) {
		
		Session  session= sessionFactory.getCurrentSession();
		session.persist(admin);
		
		return "Added";
		
	}

	
	
	public  Admin ValidateAdminDetails(Admin admin) {
		
		System.out.println("Received Id = " + admin.getAdminName());
		
		Session session = sessionFactory.getCurrentSession();
		
		SelectionQuery<Admin> query = session.createSelectionQuery("from Admin where adminName =?1",Admin.class);
		
		System.out.println(query);
		
		query.setParameter(1, admin.getAdminName());
		
		Admin AdminOfOneUser = query.uniqueResult();
		System.out.println(AdminOfOneUser);
		
		return AdminOfOneUser;
		
		
	}

}
