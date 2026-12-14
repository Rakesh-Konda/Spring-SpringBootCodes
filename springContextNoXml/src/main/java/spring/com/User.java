package spring.com;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class User {
	
	String name ="Rock";
	
	@Autowired
	Address address;

	public String getName() {
		return name;
	}
	
	public User() {
		// TODO Auto-generated constructor stub
	}

	public void setName(String name) {
		this.name = name;
	}

	public Address getAddress() {
		return address;
	}

	public void setAddress(Address address) {
		this.address = address;
	}

	@Override
	public String toString() {
		return "User [name=" + name + ", address=" + address + "]";
	}

	public User(String name, Address address) {
		super();
		this.name = name;
		this.address = address;
	}
	
	
	
	

}
