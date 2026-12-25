package com.rock.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.rock.builder.BatchBuilder;
import com.rock.dao.BatchRepository;
import com.rock.dao.CourseReposiroty;
import com.rock.dto.BatchDeatilsDTO;
import com.rock.dto.BatchRequestDTO;
import com.rock.enums.BatchStatus;
import com.rock.enums.CourseStatus;
import com.rock.exception.BatchNameAlreadyExist;
import com.rock.exception.BatchNotFoundException;
import com.rock.exception.CourseNotFoundException;
import com.rock.exception.InvalidBatchDatesException;
import com.rock.exception.InvalidBatchRequestException;
import com.rock.model.Batch;
import com.rock.model.Course;
import org.springframework.transaction.annotation.Transactional;


import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BatchServiceImpl implements BatchService {
	
	private final BatchRepository batchRepository;
	
	private final CourseReposiroty courseReposiroty;

	@Transactional
	public BatchDeatilsDTO addBatch(BatchRequestDTO batchRequestDTO) {
		
		if(batchRepository.existsByBatchName(batchRequestDTO.batchName())) {
			throw new BatchNameAlreadyExist(batchRequestDTO.batchName() + " is not available in Courses"); 
		}
		
		ValidateBatchDates(batchRequestDTO);
		
		//for creating the batch first we need to check whether that course is available or not (Checking with id)
		Course course = findActiveCourse(batchRequestDTO.courseId());
		
		Batch batch = BatchBuilder.convertBatchRequestDTOToBatch(batchRequestDTO, course);
		batchRepository.save(batch);
		return BatchBuilder.convertBatchToBatchDeatilsDTO(batch);

	}
	
	@Transactional
	public BatchDeatilsDTO updateBatch(BatchRequestDTO batchRequestDTO, long id) {
		
		Batch batch = findBatch(id);
		
		if(batchRepository.existsByBatchNameAndIdNot(batchRequestDTO.batchName(), id)) {
			throw new BatchNameAlreadyExist(batchRequestDTO.batchName() + " is already exist"); 
		}
		
		ValidateBatchDates(batchRequestDTO);
		
		Course course = findActiveCourse(batchRequestDTO.courseId());
		
		BatchBuilder.updateBatchFromBatchRequestDTO(batch, course, batchRequestDTO);
		
		return BatchBuilder.convertBatchToBatchDeatilsDTO(batch);
		
	}
	
	@Transactional(readOnly = true)
	public BatchDeatilsDTO findBatchById(long id) {
		
		Batch batch = findBatch(id);
		return BatchBuilder.convertBatchToBatchDeatilsDTO(batch);
		
	}
	
	
	@Transactional
	public BatchDeatilsDTO updateBatchStatus(long id, BatchStatus batchStatus) {
		
		if (batchStatus==BatchStatus.CANCELLED) {
			throw new InvalidBatchRequestException("Use Delete API to cancel batch");
		}
		
		Batch batch = findBatch(id);
		batch.setStatus(batchStatus);
		batchRepository.save(batch);
		
		return BatchBuilder.convertBatchToBatchDeatilsDTO(batch);
	}

	@Transactional
	public void deleteBatch(long id) {
		
		Batch batch = findBatch(id);
		batch.setStatus(BatchStatus.CANCELLED);
		batchRepository.save(batch);
		
	}

	
	@Transactional
	public List<BatchDeatilsDTO> getAllBatches(Long courseId) {
		
		 List<Batch> batches = (courseId == null) 
				 			? batchRepository.findByStatusNot(BatchStatus.CANCELLED)
							: batchRepository.findByCourseIdAndStatusNot(courseId, BatchStatus.CANCELLED);
		// System.out.println(batches.size());
		 
		 //if (batches.size()==0) findBatch(courseId);//not correct way, just checking bcz, here we are sending course_id not batch_is
		 
		 return batches.stream()
					 .map(BatchBuilder::convertBatchToBatchDeatilsDTO)
					 .toList();
	}

	

	public Batch findBatch(long id) {
		
		return batchRepository.findByIdAndStatusNot(id, BatchStatus.CANCELLED).orElseThrow(
				()-> new BatchNotFoundException("Batch is not found with this id : "+ id));
	}

	
	public Course findActiveCourse(long id) {
		
		return courseReposiroty.findByIdAndStatus(id, CourseStatus.ACTIVE).orElseThrow(
				()-> new CourseNotFoundException("Course is not found with id: "+id));
	}



	public void ValidateBatchDates(BatchRequestDTO batchRequestDTO) {
		
		if (batchRequestDTO.endDate()!= null & batchRequestDTO.endDate().isBefore(batchRequestDTO.startDate())) {
			throw new InvalidBatchDatesException("End date can not be before start date");
		}
		
	}

	
	
	

}
