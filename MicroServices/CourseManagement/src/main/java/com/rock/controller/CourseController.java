package com.rock.controller;

import java.util.List;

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
import org.springframework.web.bind.annotation.RestController;

import com.rock.dto.CourseDetailsDTO;
import com.rock.dto.CourseRequestDTO;
import com.rock.service.CourseService;
import com.rock.service.CourseServiceImpl;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/course")
public class CourseController {
	
	private final CourseServiceImpl courseService;

	@PostMapping
	public ResponseEntity<CourseDetailsDTO> addCourse(@RequestBody CourseRequestDTO courseRequestDTO){
		
		CourseDetailsDTO courseDTO = courseService.addCourse(courseRequestDTO);
		return new ResponseEntity<CourseDetailsDTO>(courseDTO, HttpStatus.CREATED);
	}
	
	
	@GetMapping("/{id}")
	public ResponseEntity<CourseDetailsDTO> getCourseById(@PathVariable long id){
		
		CourseDetailsDTO courseByIdDTO = courseService.getCourseById(id);
		return new ResponseEntity<CourseDetailsDTO>(courseByIdDTO, HttpStatus.OK);
	}
	
	
	@GetMapping
	public ResponseEntity<List<CourseDetailsDTO>> getAllCourses(){
		
		List<CourseDetailsDTO> allCourses = courseService.getAllCourses();
		return new ResponseEntity<List<CourseDetailsDTO>>(allCourses, HttpStatus.OK);
	}
	
	
	@PutMapping("/{id}")
	public ResponseEntity<CourseDetailsDTO> updateCourse(@RequestBody CourseRequestDTO courseRequestDTO, 
			@PathVariable long id){
		
		CourseDetailsDTO updateCourse = courseService.updateCourse(id,courseRequestDTO);
		return new ResponseEntity<CourseDetailsDTO>(updateCourse, HttpStatus.ACCEPTED);
		
	}
	
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteCourse(@PathVariable long id){
		
		courseService.deleteCourse(id);
		return new ResponseEntity<Void>(HttpStatus.NO_CONTENT);
	}
	
}
