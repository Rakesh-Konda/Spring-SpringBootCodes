package com.rock.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.rock.dto.PaymentDetailsDTO;
import com.rock.dto.PaymentRequestDTO;
import com.rock.service.PaymentServiceImpl;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/payment")
public class PaymentController {
	
	private final PaymentServiceImpl paymentServiceImpl;

	@PostMapping
	public ResponseEntity<PaymentDetailsDTO>  makePayment(@RequestBody PaymentRequestDTO paymentRequestDTO){
		
		PaymentDetailsDTO payment = paymentServiceImpl.makePayment(paymentRequestDTO);
		return new ResponseEntity<PaymentDetailsDTO>(payment, HttpStatus.CREATED);
	}
	
	
	@GetMapping("/{id}")
	public ResponseEntity<PaymentDetailsDTO> getPaymentById(@PathVariable Long id){
		
		PaymentDetailsDTO paymentById = paymentServiceImpl.getPaymentById(id);
		return new ResponseEntity<PaymentDetailsDTO>(paymentById, HttpStatus.OK);
	}
	
	
	@GetMapping
	public ResponseEntity<List<PaymentDetailsDTO>> getAllPayments(@RequestParam(required = false) Long enrollId){
		
		List<PaymentDetailsDTO> allPayments = paymentServiceImpl.getAllPayments(enrollId);
		return new ResponseEntity<List<PaymentDetailsDTO>>(allPayments, HttpStatus.OK);
		
	}
}
