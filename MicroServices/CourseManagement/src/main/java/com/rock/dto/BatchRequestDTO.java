package com.rock.dto;

import java.time.LocalDate;

import lombok.Builder;

@Builder
public record BatchRequestDTO (
		String batchName,
		LocalDate startDate,
		LocalDate endDate,
		Long courseId
		){

}
