package com.rock.builder;

import com.rock.dto.PaymentDetailsDTO;
import com.rock.enums.PaymentStatus;
import com.rock.model.Enrollment;
import com.rock.model.Payment;

public class PaymentBuilder {

	public static Payment buildPaymet(Enrollment enrollment, PaymentStatus status, String transactionId) {
		
		return Payment.builder()
				.enrollment(enrollment)
				.status(status)
				.transactionId(transactionId)
				.build();
		
	}
	
	public static PaymentDetailsDTO buildPaymentDetailsDTOFromPayment(Payment payment) {

		return PaymentDetailsDTO.builder()
			.id(payment.getId())
			.enrollmenrId(payment.getEnrollment().getId())
			.amount(payment.getEnrollment().getAmount())
			.status(payment.getStatus())
			.transactionId(payment.getTransactionId())
			.build();

	}

	
}
