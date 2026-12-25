package com.rock.dto;

import com.rock.enums.EnrollmentStatus;

import lombok.Builder;

@Builder
public record EnrollmentDetailsDTO (
		Long studentId, 
		Long BatchId,
		Double amount,
		EnrollmentStatus status
		
		){

}
