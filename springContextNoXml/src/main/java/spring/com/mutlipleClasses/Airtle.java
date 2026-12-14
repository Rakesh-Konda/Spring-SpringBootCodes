package spring.com.mutlipleClasses;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public  class Airtle implements Sim {

	@Override
	public void call() {
		System.out.println("Airtel Calling..........");
	}

}
