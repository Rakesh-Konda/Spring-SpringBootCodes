package com.rock.service;

import java.util.List;

import com.rock.dto.BatchDeatilsDTO;
import com.rock.dto.BatchRequestDTO;
import com.rock.enums.BatchStatus;

public interface BatchService {

	public BatchDeatilsDTO addBatch(BatchRequestDTO batchRequestDTO) ;
	
	public BatchDeatilsDTO findBatchById(long id);
	
	public List<BatchDeatilsDTO> getAllBatches(Long courseId);
	
	public BatchDeatilsDTO updateBatch(BatchRequestDTO batchRequestDTO, long id) ;
	
	public BatchDeatilsDTO updateBatchStatus(long id, BatchStatus batchStatus) ;
	
}

