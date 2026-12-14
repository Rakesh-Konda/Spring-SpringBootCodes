package spring.com;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import spring.com.mutlipleClasses.Jio;
import spring.com.mutlipleClasses.SimTest;

public class Test {

	public static void main(String[] args) {
		
		
		//ApplicationContext container= new ClassPathXmlApplicationContext("beans.xml");
		
		ApplicationContext container= new AnnotationConfigApplicationContext(Configurations.class);
		//Student Studentbean = container.getBean("std1", Student.class);
		
		//Student studdentbean2= container.getBean("std", Student.class);
		
		//System.out.println(Studentbean);
		
		//System.out.println(studdentbean2);
		
		//User user = container.getBean("user", User.class);
		
		//Address address = container.getBean("add", Address.class);
		
		//System.out.println(user);
		
		//System.out.println(address);
		
		SimTest simTesting = container.getBean("simTest", SimTest.class);
		
		simTesting.test();
		
		Jio jio1 = container.getBean("jio", Jio.class);
		Jio jio2 = container.getBean("jio", Jio.class);
		
		System.out.println(jio1.hashCode());
		System.out.println(jio2.hashCode());
		

	}

}
