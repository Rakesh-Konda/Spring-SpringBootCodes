package com.rock.builder;

import com.rock.dto.BatchDeatilsDTO;
import com.rock.dto.BatchRequestDTO;
import com.rock.model.Batch;
import com.rock.model.Course;

public class BatchBuilder {

	public static Batch convertBatchRequestDTOToBatch(BatchRequestDTO batchRequestDTO, Course course) {
		
		return Batch.builder()
				.batchName(batchRequestDTO.batchName())
				.startDate(batchRequestDTO.startDate())
				.endDate(batchRequestDTO.endDate())
				.course(course)
				.build();
	}
	
	
	public static BatchDeatilsDTO convertBatchToBatchDeatilsDTO(Batch batch) {
		
		return BatchDeatilsDTO.builder()
				.id(batch.getId())
				.batchName(batch.getBatchName())
				.startDate(batch.getStartDate())
				.endDate(batch.getEndDate())
				.couseTitle(batch.getCourse().getTitle())
				.courseId(batch.getCourse().getId())
				.courseStatus(batch.getStatus())
				.build();
		
	}
	
	public static void updateBatchFromBatchRequestDTO(Batch batch, Course course, BatchRequestDTO batchRequestDTO) {
		
		batch.setStartDate(batchRequestDTO.startDate());
		batch.setEndDate(batchRequestDTO.endDate());
		batch.setBatchName(batchRequestDTO.batchName());
		batch.setCourse(course);
		
	}
	
	
}
