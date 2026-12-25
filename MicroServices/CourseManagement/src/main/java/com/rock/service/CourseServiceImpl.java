package com.rock.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.rock.builder.CouserBuilder;
import com.rock.dao.CourseReposiroty;
import com.rock.dto.CourseDetailsDTO;
import com.rock.dto.CourseRequestDTO;
import com.rock.enums.CourseStatus;
import com.rock.exception.CourseNotFoundException;
import com.rock.model.Course;
import com.rock.model.Course.CourseBuilder;

import io.swagger.v3.oas.annotations.servers.Server;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {
	
	private final CourseReposiroty courseReposiroty;
	
	

	@Transactional
	public CourseDetailsDTO addCourse(CourseRequestDTO courseRequestDTO) {
		
		Course course = CouserBuilder.convertCourseRequestDTOToCourse(courseRequestDTO);
		
		courseReposiroty.save(course);
		return CouserBuilder.convertCourseToCourseDetailsDTO(course);
		
	}

	
	public List<CourseDetailsDTO> getAllCourses() {
		
		List<Course> courseList = courseReposiroty.findByStatus(CourseStatus.ACTIVE);
		return courseList.stream()
				.map(CouserBuilder::convertCourseToCourseDetailsDTO)
				.toList();
		
	}



	public CourseDetailsDTO getCourseById(long id) {
		
		Course course = findActiveCourse(id);
		return CouserBuilder.convertCourseToCourseDetailsDTO(course);
	}
	
	
	@Transactional
	public CourseDetailsDTO updateCourse(long id, CourseRequestDTO courseRequestDTO) {
		
		Course course = findActiveCourse(id);
		
		CouserBuilder.updateCourseRequestDTOToCourse(courseRequestDTO, course);
		courseReposiroty.save(course);
		return CouserBuilder.convertCourseToCourseDetailsDTO(course);
		
		
	}
	
	
	public void deleteCourse(long id) {
		
		Course course = findActiveCourse(id);
		
		course.setStatus(CourseStatus.INACTIVE);
		courseReposiroty.save(course);
		
	}
	
	
	public Course findActiveCourse(long id) {
		
		return courseReposiroty.findByIdAndStatus(id, CourseStatus.ACTIVE).orElseThrow(
				()-> new CourseNotFoundException("Course is not found with id: "+id));
	}


	


	



	
}
