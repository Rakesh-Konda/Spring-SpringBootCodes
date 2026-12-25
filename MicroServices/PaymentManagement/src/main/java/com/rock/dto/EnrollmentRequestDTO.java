package com.rock.dto;

import lombok.Builder;

@Builder
public record EnrollmentRequestDTO(
		Long studentId,
		Long BatchId, 
		Double amount
		) {

}
