package com.rock.dao;

import java.lang.StackWalker.Option;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.rock.enums.CourseStatus;
import com.rock.model.Course;

@Repository
public interface CourseReposiroty extends JpaRepository<Course, Long> {

	public Optional<Course> findByIdAndStatus(long id, CourseStatus status);
	
	public List<Course> findByStatus(CourseStatus status);
	
}
