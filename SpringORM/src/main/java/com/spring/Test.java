package com.spring;

import java.util.List;

import javax.sql.DataSource;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.mysql.cj.x.protobuf.MysqlxCrud;


@Component
public class Test {
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ApplicationContext context =new AnnotationConfigApplicationContext(Config.class);

		Crud crud =context.getBean(Crud.class);

		crud.execute();
	   
	   
	        
     
	}
	
}


