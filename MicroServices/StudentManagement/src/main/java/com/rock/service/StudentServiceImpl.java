package com.rock.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.rock.builder.StudentBuilder;
import com.rock.dao.StudentRepository;
import com.rock.dto.StudentDetailsDTO;
import com.rock.dto.StudentRequestDTO;
import com.rock.enums.StudentStatus;
import com.rock.model.Student;
import com.rock.service.exception.EmailAlreadyExistsException;
import com.rock.service.exception.StudentNotFoundException;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

	private final StudentRepository studentRepository;
	
	@Override
	public StudentDetailsDTO addStudent(StudentRequestDTO studentRequestDTO) {
		
		Student student = StudentBuilder.convertStudentRequestDTOToStudent(studentRequestDTO);
		Student save = studentRepository.save(student);
		
		return StudentBuilder.convertStudentTOStudentDetailsDTO(save);
		
	}

	public StudentDetailsDTO getStudentById(long id) {
		
		Student student = findActiveStudents(id);
		return StudentBuilder.convertStudentTOStudentDetailsDTO(student);

	}
	
	
	
	public List<StudentDetailsDTO> getAllStudents() {
		return studentRepository.findByStatus(StudentStatus.ACTIVE)
				.stream()
				.map(StudentBuilder::convertStudentTOStudentDetailsDTO) //takes each student form StudentObj and converts into DTO
				.toList();
	}
	
	@Transactional
	public StudentDetailsDTO updateStudent(long id, StudentRequestDTO studentRequestDTO) {
		
		Student student = findActiveStudents(id);
		
		//System.out.println(studentRepository.existsByEmailAndIdNot(studentRequestDTO.email(), id));
		
		if (studentRepository.existsByEmailAndIdNot(studentRequestDTO.email(), id)) {
			throw new EmailAlreadyExistsException("Email already exists.");
		}
		
		StudentBuilder.updateStudentFromStudentRequestDTO(student, studentRequestDTO);
		studentRepository.save(student);
		return StudentBuilder.convertStudentTOStudentDetailsDTO(student);
		
	}
	
	@Transactional
	public void DeleteStudent(long id) {
		
		Student student = findActiveStudents(id);
		
		student.setStatus(StudentStatus.INACTIVE);
		studentRepository.save(student);
	}
	
	
	public Student findActiveStudents(long id) {
		
		return studentRepository.findByIdAndStatus(id, StudentStatus.ACTIVE).orElseThrow(
			()->	new StudentNotFoundException("No  student was found with id: "+id));
	}

	

	

	
	

}
