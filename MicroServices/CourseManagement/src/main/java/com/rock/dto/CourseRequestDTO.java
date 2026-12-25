package com.rock.dto;

import java.time.LocalDate;

import lombok.Builder;

@Builder
public record CourseRequestDTO (
		String title,
		String descirption, 
		Double price) {

}
