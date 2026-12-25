package com.rock.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.rock.enums.StudentStatus;

import lombok.Builder;

@Builder
public record StudentDetailsDTO (		
		 Long id,
		 String studentCode,
		 String firstName,
		 String lastName,
		 String email,
		 String phone,
		 StudentStatus status,
		 LocalDateTime createdAt,
		LocalDateTime updatedAt,
		boolean isActive 
		){

}
