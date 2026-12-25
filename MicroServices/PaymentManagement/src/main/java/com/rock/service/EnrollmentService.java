package com.rock.service;

import java.util.List;

import com.rock.dto.EnrollmentDetailsDTO;
import com.rock.dto.EnrollmentRequestDTO;

public interface EnrollmentService {

	public EnrollmentDetailsDTO addEnrollment(EnrollmentRequestDTO enrollmentRequestDTO) ;
	
	public EnrollmentDetailsDTO getEnrollById(Long id);
	
	public List<EnrollmentDetailsDTO> getAllEnrolls(Long id) ;
	
	public void cancelEnrollment(Long id);
}
