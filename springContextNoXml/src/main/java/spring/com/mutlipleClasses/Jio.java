package spring.com.mutlipleClasses;

import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Primary
//@Scope("prototype")
public class Jio implements Sim {

	@Override
	public void call() {
		System.out.println("Jio Calling...");
		
	}

}
