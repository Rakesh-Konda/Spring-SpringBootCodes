package com.rock.service;

import java.util.List;

import com.rock.dto.StudentDetailsDTO;
import com.rock.dto.StudentRequestDTO;

public interface StudentService {
	
	public StudentDetailsDTO addStudent(StudentRequestDTO studentRequestDTO);
	
	public StudentDetailsDTO getStudentById(long id) ;
	
	public List<StudentDetailsDTO> getAllStudents();
	
	public StudentDetailsDTO updateStudent(long id, StudentRequestDTO studentRequestDTO);
	
	public void DeleteStudent(long id);
	
}
