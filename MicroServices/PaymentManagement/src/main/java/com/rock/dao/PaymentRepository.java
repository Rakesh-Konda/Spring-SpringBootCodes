package com.rock.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.rock.model.Payment;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {
	
	public List<Payment> findByEnrollmentId(Long enrollId);

}
