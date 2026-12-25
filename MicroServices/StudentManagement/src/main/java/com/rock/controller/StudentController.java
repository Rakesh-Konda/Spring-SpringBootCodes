package com.rock.controller;

import java.awt.print.Pageable;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.rock.dao.StudentRepository;
import com.rock.dto.StudentDetailsDTO;
import com.rock.dto.StudentRequestDTO;
import com.rock.model.Student;
import com.rock.service.StudentService;
import com.rock.service.StudentServiceImpl;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/student")
public class StudentController {
	
	private final StudentServiceImpl studentServiceImpl;
	private  final StudentRepository studentRepository;

	@PostMapping
	public ResponseEntity<StudentDetailsDTO> addStudent(@RequestBody StudentRequestDTO studentRequestDTO) {
		
		StudentDetailsDTO studentDTO = studentServiceImpl.addStudent(studentRequestDTO);
		return new ResponseEntity<>(studentDTO, HttpStatus.CREATED);
		
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<StudentDetailsDTO> getStudentById(@PathVariable long id) {
		
		 StudentDetailsDTO studentById = studentServiceImpl.getStudentById(id);
		return new ResponseEntity<StudentDetailsDTO>(studentById, HttpStatus.OK);
	}
	
	@GetMapping
	public ResponseEntity<List<StudentDetailsDTO>> getAllStudents(){
		
		List<StudentDetailsDTO> allStudents = studentServiceImpl.getAllStudents();
		return new ResponseEntity<List<StudentDetailsDTO>>(allStudents, HttpStatus.OK);
	}
	
	
	@PutMapping("/{id}")
	public ResponseEntity<StudentDetailsDTO>updateStudent(@PathVariable long id, @RequestBody StudentRequestDTO studentRequestDTO){
		
		StudentDetailsDTO updateStudent = studentServiceImpl.updateStudent(id, studentRequestDTO);		
		return new ResponseEntity<StudentDetailsDTO>(updateStudent, HttpStatus.OK);
		
	}
	
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> DeleteStudent(@PathVariable long id){
		
		studentServiceImpl.DeleteStudent(id);
		return new ResponseEntity<Void>(HttpStatus.NO_CONTENT);
	}
	
	@GetMapping("/page")
	public Page<Student> studentsListWithPage(@RequestParam int page, @RequestParam int limit){
		
		PageRequest pageRequest = PageRequest.of(page, limit);
		
		Page<Student> pages = studentRepository.findAll(pageRequest);
		return pages;
	}
}
