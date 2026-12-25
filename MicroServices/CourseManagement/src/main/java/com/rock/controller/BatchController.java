package com.rock.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.rock.dto.BatchDeatilsDTO;
import com.rock.dto.BatchRequestDTO;
import com.rock.enums.BatchStatus;
import com.rock.service.BatchServiceImpl;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/batch")
public class BatchController {

	private final BatchServiceImpl batchServiceImpl;
	
	@PostMapping
	public ResponseEntity<BatchDeatilsDTO> addBatch(@RequestBody BatchRequestDTO batchRequestDTO){
		
		BatchDeatilsDTO batch = batchServiceImpl.addBatch(batchRequestDTO);
		return new ResponseEntity<BatchDeatilsDTO>(batch, HttpStatus.CREATED);
	}
	
	//We can pass id as optional via requestParams
	@GetMapping
	public ResponseEntity<List<BatchDeatilsDTO>> getAllBatches(@RequestParam (required = false) Long courseId){
		
		List<BatchDeatilsDTO> allBatches = batchServiceImpl.getAllBatches(courseId);
		return new ResponseEntity<List<BatchDeatilsDTO>>(allBatches, HttpStatus.OK);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<BatchDeatilsDTO> findBatchById(@PathVariable long id){
		
		BatchDeatilsDTO batchById = batchServiceImpl.findBatchById(id);
		return new ResponseEntity<BatchDeatilsDTO>(batchById, HttpStatus.OK);
	}
	
	
	@PutMapping("/{id}")
	public ResponseEntity<BatchDeatilsDTO> updateBatch(@RequestBody BatchRequestDTO  batchRequestDTO, @PathVariable  long id){
		
		BatchDeatilsDTO updateBatch = batchServiceImpl.updateBatch(batchRequestDTO, id);
		return new ResponseEntity<BatchDeatilsDTO>(updateBatch, HttpStatus.CREATED);
	}
	
	@PatchMapping("/{id}")
	public ResponseEntity<BatchDeatilsDTO> updateBatchStatus(@PathVariable long id, @RequestBody BatchStatus batchStatus){
		
		BatchDeatilsDTO updateBatchStatus = batchServiceImpl.updateBatchStatus(id, batchStatus);
		return new ResponseEntity<BatchDeatilsDTO>(updateBatchStatus, HttpStatus.OK);
	}
	
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteBatch(@PathVariable long id){
	
		batchServiceImpl.deleteBatch(id);
		return new ResponseEntity<Void>(HttpStatus.NO_CONTENT);
		
	}
	
	
	
}
