package spring.com.mutlipleClasses;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class SimTest {
	
	@Autowired
	@Qualifier("jio")
	Sim sim;
	
	 public void test() {
		 sim.call();
	}

}
