package spring.com;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Address {
	
	@Value("${street1}")
	String street;
	
	int hNo=1;

	public Address() {
		// TODO Auto-generated constructor stub
	}
	
	public String getStreet() {
		return street;
	}

	public void setStreet(String street) {
		this.street = street;
	}

	public int gethNo() {
		return hNo;
	}

	public void sethNo(int hNo) {
		this.hNo = hNo;
	}

	@Override
	public String toString() {
		return "addrerss [street=" + street + ", hNo=" + hNo + "]";
	}

	public Address(String street, int hNo) {
		super();
		this.street = street;
		this.hNo = hNo;
	}
	
	

}
