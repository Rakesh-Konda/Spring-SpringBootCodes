package com.spring;

import java.util.List;

import javax.sql.DataSource;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ApplicationContext context =
		        new AnnotationConfigApplicationContext(Config.class);

		JdbcTemplate jt = context.getBean("getJdbcTemplate",JdbcTemplate.class);

		String insertQuery =
                "insert into student(id,name,city) values(?,?,?)";
		
		int insertResult = jt.update(insertQuery,102,"Rahul","Hyderabad");

        System.out.println("Inserted = " + insertResult);
        
        
        
        
        String updateQuery = "update student set city=? where id=?";

        int updateResult = jt.update( updateQuery,"Bangalore", 101);

        System.out.println("Updated = " + updateResult);
        
        
        
        
        
        String selectOne =
                "select * from student where id=?";

        Student student = jt.queryForObject(
                selectOne,(rs, rowNum) -> new Student(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("city")),
                101);

        System.out.println(student);
        
        
        
        
        
        
        String selectAll =
                "select * from student";

        List<Student> students = jt.query(
                selectAll,
                (rs, rowNum) -> new Student(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("city")));

        students.forEach(System.out::println);
        
        
        
        
        
        
        String deleteQuery =
                "delete from student where id=?";

        int deleteResult =
                jt.update(deleteQuery, 101);

        System.out.println("Deleted = " + deleteResult);

        
		
	}

}
