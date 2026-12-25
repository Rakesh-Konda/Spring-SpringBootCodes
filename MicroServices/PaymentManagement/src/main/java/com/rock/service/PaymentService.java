package com.rock.service;

import java.util.List;

import com.rock.dto.PaymentDetailsDTO;
import com.rock.dto.PaymentRequestDTO;

public interface PaymentService {

	public PaymentDetailsDTO makePayment(PaymentRequestDTO paymentRequestDTO) ;
	
	public PaymentDetailsDTO getPaymentById(Long id) ;
	
	public List<PaymentDetailsDTO> getAllPayments(Long enrollId);
}
