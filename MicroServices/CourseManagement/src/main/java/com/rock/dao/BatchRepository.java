package com.rock.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.rock.enums.BatchStatus;
import com.rock.model.Batch;

@Repository
public interface BatchRepository extends JpaRepository<Batch, Long> {
	
	public boolean existsByBatchName(String batchName);
	
	public Optional<Batch> findByIdAndStatusNot (long id, BatchStatus status);
	
	public List<Batch> findByStatusNot(BatchStatus status);
	
	public List<Batch> findByCourseIdAndStatusNot(long id, BatchStatus status);
	
	public boolean existsByBatchNameAndIdNot(String batchName, Long id);

}
