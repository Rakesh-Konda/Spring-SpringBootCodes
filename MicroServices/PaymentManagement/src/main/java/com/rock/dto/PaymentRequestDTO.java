package com.rock.dto;

import lombok.Builder;

@Builder
public record PaymentRequestDTO(
		Long enrollment_id,
		boolean success
		) {

}
