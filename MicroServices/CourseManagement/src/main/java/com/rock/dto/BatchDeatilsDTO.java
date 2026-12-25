package com.rock.dto;

import java.time.LocalDate;

import com.rock.enums.BatchStatus;

import lombok.Builder;

@Builder
public record BatchDeatilsDTO (
		Long id,
		String batchName,
		LocalDate startDate,
		LocalDate endDate,
		BatchStatus courseStatus,
		String couseTitle,
		Long courseId
		) {

}
