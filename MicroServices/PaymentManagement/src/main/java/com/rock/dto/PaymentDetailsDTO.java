package com.rock.dto;

import com.rock.enums.PaymentStatus;

import lombok.Builder;

@Builder
public record PaymentDetailsDTO(
		Long id,
		Long enrollmenrId,
		Double amount,
		PaymentStatus status,
		String transactionId
		
		) {

}
