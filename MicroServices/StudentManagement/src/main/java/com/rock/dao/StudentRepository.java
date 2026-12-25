package com.rock.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.rock.enums.StudentStatus;
import com.rock.model.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

	public Optional<Student> findByIdAndStatus(long id, StudentStatus status);
	
	public List<Student> findByStatus(StudentStatus status);
	
	public boolean existsByEmailAndIdNot(String mail, long id);
	
}
