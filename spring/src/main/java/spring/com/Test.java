package spring.com;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {

	public static void main(String[] args) {
		
		
		ApplicationContext container= new ClassPathXmlApplicationContext("beans.xml");
		
		//Student Studentbean = container.getBean("std1", Student.class);
		
		Student studdentbean2= container.getBean("std", Student.class);
		
		//System.out.println(Studentbean);
		
		System.out.println(studdentbean2);
		
		User user = container.getBean("user", User.class);
		
		//Address address = container.getBean("add", Address.class);
		
		System.out.println(user);
		
		//System.out.println(address);

	}

}
