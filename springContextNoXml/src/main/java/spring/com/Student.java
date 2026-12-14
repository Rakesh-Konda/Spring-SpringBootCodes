package spring.com;

import java.util.*;

public class Student {
	
	int id;
	String name;
	List<String> skills;
	Map<String, Integer> education;
	

	public Student() {
		// TODO Auto-generated constructor stub
	}
	
	
	
	



	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}


	public List<String> getSkills() {
		return skills;
	}







	public void setSkills(List<String> skills) {
		this.skills = skills;
	}


	public Map<String, Integer> getEducation() {
		return education;
	}

	public void setEducation(Map<String, Integer> education) {
		this.education = education;
	}







	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", skills=" + skills + ", "
				+ "education=" + education + "]";
	}


	public Student(int id, String name, List<String> skills, Map<String, Integer> education) {
		super();
		this.id = id;
		this.name = name;
		this.skills = skills;
		this.education = education;
	}
	
	
	

}
