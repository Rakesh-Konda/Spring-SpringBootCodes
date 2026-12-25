package com.rock.service;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.rock.builder.PaymentBuilder;
import com.rock.dao.EnrollmentRespository;
import com.rock.dao.PaymentRepository;
import com.rock.dto.PaymentDetailsDTO;
import com.rock.dto.PaymentRequestDTO;
import com.rock.enums.EnrollmentStatus;
import com.rock.enums.PaymentStatus;
import com.rock.exception.EnrollmentNotFoundException;
import com.rock.exception.InValidaEnrollmentException;
import com.rock.exception.PaymentNotFoundException;
import com.rock.model.Enrollment;
import com.rock.model.Payment;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {
	
	private final PaymentRepository paymentRepository;
	private final EnrollmentRespository enrollmentRespository;

	
	@Transactional
	public PaymentDetailsDTO makePayment(PaymentRequestDTO paymentRequestDTO) {
		
		Enrollment enrollment = enrollmentRespository.findByIdAndStatusNot(paymentRequestDTO.enrollment_id(), 
				EnrollmentStatus.CANCELLED).
					orElseThrow(()-> new EnrollmentNotFoundException("enrollment not found with id: "+paymentRequestDTO.enrollment_id()));
	
		if(enrollment.getStatus()==EnrollmentStatus.ACTIVE) {
			throw new InValidaEnrollmentException("Enrollment is already done");
		}
		
		PaymentStatus status = paymentRequestDTO.success() ? PaymentStatus.SUCCESS : PaymentStatus.FAILED;
		
		Payment payment = PaymentBuilder.buildPaymet(enrollment, status, generateTransactionId());
		
		paymentRepository.save(payment);
		
		if (status == PaymentStatus.SUCCESS) {
			enrollment.setStatus(EnrollmentStatus.ACTIVE);
			enrollmentRespository.save(enrollment);
		}
		
		return PaymentBuilder.buildPaymentDetailsDTOFromPayment(payment);
	
	}
	
	
	
	
	private String generateTransactionId() {

		return "TXN" + UUID.randomUUID().toString().replace("-", "").substring(0, 12).toUpperCase();

	}




	public PaymentDetailsDTO getPaymentById(Long id) {
		
		Payment payment = paymentRepository.findById(id).orElseThrow(
				()-> new PaymentNotFoundException("paymene is not found with id: "+ id));
		
		return PaymentBuilder.buildPaymentDetailsDTOFromPayment(payment);
	}


	@Transactional
	public List<PaymentDetailsDTO> getAllPayments(Long enrollId) {
		
		List<Payment> payment= (enrollId == null) 
								? paymentRepository.findAll()
								: paymentRepository.findByEnrollmentId(enrollId);
		
		return payment.stream()
				.map(PaymentBuilder::buildPaymentDetailsDTOFromPayment)
				.toList();
	}

	
	
}
