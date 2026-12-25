package com.rock.service;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.rock.builder.EnrollmentBuilder;
import com.rock.configs.CourseClient;
import com.rock.dao.EnrollmentRespository;
import com.rock.dto.CourseDetailsDTO;
import com.rock.dto.EnrollmentDetailsDTO;
import com.rock.dto.EnrollmentRequestDTO;
import com.rock.dto.StudentDetailsDTO;
import com.rock.enums.EnrollmentStatus;
import com.rock.exception.EnrollmentAlreadyExistsException;
import com.rock.exception.EnrollmentNotFoundException;
import com.rock.exception.InValidaEnrollmentException;
import com.rock.exception.StudentNotFoundException;
import com.rock.model.Enrollment;
import com.rock.restClient.StudentClinet;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EnrollmentServiceImpl implements EnrollmentService{

	private final EnrollmentRespository enrollmentRespository;
	
	private final StudentClinet studentClinet;
	private final CourseClient courseClient;
	
	@Transactional
	public EnrollmentDetailsDTO addEnrollment(EnrollmentRequestDTO enrollmentRequestDTO) {
		
		ResponseEntity<StudentDetailsDTO> studentDetailsDTO = studentClinet.getStudentById(enrollmentRequestDTO.studentId());
		
		ResponseEntity<CourseDetailsDTO> courseById = courseClient.getCourseById(enrollmentRequestDTO.BatchId());
		
		System.out.println("Came from course "+courseById);
		
		System.out.println(studentDetailsDTO);
		
		if (studentDetailsDTO == null) {
			throw new StudentNotFoundException("student not foudn wiht this id : "+ enrollmentRequestDTO.studentId());
		}
		
		if (enrollmentRespository.existsByStudentIdAndBatchIdAndStatusNot(enrollmentRequestDTO.studentId(),
			enrollmentRequestDTO.BatchId(), EnrollmentStatus.CANCELLED)) {
			throw new EnrollmentAlreadyExistsException("Student Id "+ enrollmentRequestDTO.studentId()+
					" Batch ID "+ enrollmentRequestDTO.BatchId()+  " enrollement already exists ");
		}
		
		Enrollment enrollment = EnrollmentBuilder.converEnrollmentRequestDTOToEnrollment(enrollmentRequestDTO);
		enrollmentRespository.save(enrollment);
		return EnrollmentBuilder.convertEnrollmentToEnrollmentDetailsDTO(enrollment);
		
	}

	
	public EnrollmentDetailsDTO getEnrollById(Long id) {
		
		Enrollment enrollment = findById(id);
		return EnrollmentBuilder.convertEnrollmentToEnrollmentDetailsDTO(enrollment);
	}
	
	
	public Enrollment findById(long id) {
		
		return enrollmentRespository.findByIdAndStatusNot(id, EnrollmentStatus.CANCELLED).orElseThrow(
				()-> new EnrollmentNotFoundException("Enrollment not found with id : "+ id));	
	}


	public List<EnrollmentDetailsDTO> getAllEnrolls(Long id) {
		
		//System.out.println(studentClinet.getAllStudents());
		
		List<Enrollment> enrolls=
				(id == null) 
							? enrollmentRespository.findByStatusNot(EnrollmentStatus.CANCELLED)
							: enrollmentRespository.findByStudentIdAndStatusNot(id, EnrollmentStatus.CANCELLED);
		
		//if(enrolls.size()==0) throw new EnrollmentNotFoundException("Enrollment not found with id : "+ id);
		return enrolls.stream()
			.map(EnrollmentBuilder::convertEnrollmentToEnrollmentDetailsDTO)
			.toList();
	}


	@Transactional
	public void cancelEnrollment(Long id) {
		
		Enrollment enroll = findById(id);
		
		if (enroll.getStatus() ==EnrollmentStatus.ACTIVE) {
			throw new InValidaEnrollmentException("Paid enrollment can not be cancelled");
		}
		
		enroll.setStatus(EnrollmentStatus.CANCELLED);
		enrollmentRespository.save(enroll);
		
	}
	
	
	
	
}
