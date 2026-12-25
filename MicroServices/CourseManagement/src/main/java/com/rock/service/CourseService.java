package com.rock.service;

import java.util.List;

import com.rock.dto.CourseDetailsDTO;
import com.rock.dto.CourseRequestDTO;

public interface CourseService {

	public CourseDetailsDTO addCourse(CourseRequestDTO courseRequestDTO) ;
	
	public CourseDetailsDTO getCourseById(long id);
	
	public List<CourseDetailsDTO> getAllCourses();
	
	public CourseDetailsDTO updateCourse(long id, CourseRequestDTO courseRequestDTO);
	
	public void deleteCourse(long id);
	
}
