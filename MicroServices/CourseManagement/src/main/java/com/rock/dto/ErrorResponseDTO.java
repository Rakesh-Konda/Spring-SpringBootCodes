package com.rock.dto;

import java.time.LocalDateTime;

import lombok.Builder;

@Builder
public record ErrorResponseDTO(
		String message,
		Integer value,
		LocalDateTime time
		) {

}
