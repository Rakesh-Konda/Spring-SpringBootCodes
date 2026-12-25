package com.rock.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.rock.enums.EnrollmentStatus;
import com.rock.model.Enrollment;

@Repository
public interface EnrollmentRespository extends JpaRepository<Enrollment, Long> {

	public boolean existsByStudentIdAndBatchIdAndStatusNot(Long studentId , Long batchId, EnrollmentStatus status);

	public Optional<Enrollment> findByIdAndStatusNot(long id, EnrollmentStatus status);
	
	public List<Enrollment> findByStatusNot(EnrollmentStatus status);
	
	public List<Enrollment> findByStudentIdAndStatusNot(long id, EnrollmentStatus status);
}

