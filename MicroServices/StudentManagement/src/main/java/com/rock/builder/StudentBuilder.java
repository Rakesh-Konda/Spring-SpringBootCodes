package com.rock.builder;

import com.rock.dto.StudentDetailsDTO;
import com.rock.dto.StudentRequestDTO;
import com.rock.enums.StudentStatus;
import com.rock.model.Student;

public class StudentBuilder {

	public static Student convertStudentRequestDTOToStudent(StudentRequestDTO studentRequestDTO) {
		
		return Student.builder()
		.firstName(studentRequestDTO.firstName())
		.lastName(studentRequestDTO.lastName())
		.email(studentRequestDTO.email())
		.phone(studentRequestDTO.phone())
		.build();
	}
	
	
	public static StudentDetailsDTO convertStudentTOStudentDetailsDTO(Student student) {
		
		return StudentDetailsDTO.builder()
		.id(student.getId())
		.studentCode(student.getStudentCode())
		.firstName(student.getFirstName())
		.lastName(student.getLastName())
		.email(student.getEmail())
		.phone(student.getPhone())
		.status(student.getStatus())
		.createdAt(student.getCreatedAt())
		.updatedAt(student.getUpdatedAt())
		.isActive(student.isActive())
		.build();
		
	}
	
	public static void updateStudentFromStudentRequestDTO(Student student, StudentRequestDTO studentRequestDTO) {
		
		student.setFirstName(studentRequestDTO.firstName());
		student.setLastName(studentRequestDTO.lastName());
		student.setEmail(studentRequestDTO.email());
		student.setPhone(studentRequestDTO.phone());
		
	}
	
}
