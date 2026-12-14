package com.rock.model;

import java.util.List;

import org.hibernate.annotations.Cascade;
import org.hibernate.annotations.ManyToAny;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Person {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int personId;
	
	@Column(unique = true, nullable = false)
	private String username;
	
	@Column(nullable = false)
	private String password;
	
	@ManyToAny(cascade =  CascadeType.ALL, fetch =  FetchType.EAGER)
	@JoinTable(name="person_authorities",
				joinColumns = {@JoinColumn(name="person_id")},
				inverseJoinColumns = {@JoinColumn(name="authority_id")})
	private List<Authority> authority;

	public Person(String username, String password, List<Authority> authority) {
		super();
		this.username = username;
		this.password = password;
		this.authority = authority;
	}

	public Person(String username, String password) {
		super();
		this.username = username;
		this.password = password;
	}
	
	
	
	
}
