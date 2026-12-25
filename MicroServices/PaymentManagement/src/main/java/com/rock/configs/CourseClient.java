package com.rock.configs;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.rock.dto.CourseDetailsDTO;

@FeignClient(name = "CourseManagement")
public interface CourseClient {

	@GetMapping("/course/{id}")
	public ResponseEntity<CourseDetailsDTO> getCourseById(@PathVariable long id);
	
}
