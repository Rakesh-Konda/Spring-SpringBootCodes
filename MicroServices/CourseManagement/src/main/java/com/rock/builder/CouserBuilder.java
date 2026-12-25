package com.rock.builder;

import com.rock.dto.CourseDetailsDTO;
import com.rock.dto.CourseRequestDTO;
import com.rock.enums.CourseStatus;
import com.rock.model.Course;

public class CouserBuilder {
	
	public static Course convertCourseRequestDTOToCourse(CourseRequestDTO courseRequestDTO) {
	
		return Course.builder()
				.title(courseRequestDTO.title())
				.description(courseRequestDTO.descirption())
				.price(courseRequestDTO.price())
				.build();
	}
	
	public static CourseDetailsDTO convertCourseToCourseDetailsDTO(Course course) {
		
		return CourseDetailsDTO.builder()
				.titel(course.getTitle())
				.description(course.getDescription())
				.price(course.getPrice())
				.staus(course.getStatus())
				.build();
		
	}
	
	
	public static void updateCourseRequestDTOToCourse(CourseRequestDTO courseRequestDTO, Course course) {
		
		course.setTitle(courseRequestDTO.title());
		course.setDescription(courseRequestDTO.descirption());
		course.setPrice(courseRequestDTO.price());
	}

}
