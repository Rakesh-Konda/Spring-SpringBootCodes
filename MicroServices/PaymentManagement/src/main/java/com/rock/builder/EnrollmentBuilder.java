package com.rock.builder;

import com.rock.dto.EnrollmentDetailsDTO;
import com.rock.dto.EnrollmentRequestDTO;
import com.rock.model.Enrollment;

public class EnrollmentBuilder {

	public static Enrollment converEnrollmentRequestDTOToEnrollment(EnrollmentRequestDTO enrollmentRequestDTO) {
		
		return Enrollment.builder()
				.studentId(enrollmentRequestDTO.studentId())
				.batchId(enrollmentRequestDTO.BatchId())
				.amount(enrollmentRequestDTO.amount())
				.build();
	}
	
	
	
	public static EnrollmentDetailsDTO convertEnrollmentToEnrollmentDetailsDTO(Enrollment enrollment) {
		
		return EnrollmentDetailsDTO.builder()
				.studentId(enrollment.getStudentId())
				.BatchId(enrollment.getBatchId())
				.amount(enrollment.getAmount())
				.status(enrollment.getStatus())
				.build();
	}
	
}
