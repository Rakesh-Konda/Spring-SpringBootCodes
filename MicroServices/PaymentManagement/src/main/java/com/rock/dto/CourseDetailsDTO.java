package com.rock.dto;

import com.rock.enums.CourseStatus;

import lombok.Builder;

@Builder
public record CourseDetailsDTO(
		String titel,
		String description,
		Double price,
		CourseStatus staus) 
{

}
