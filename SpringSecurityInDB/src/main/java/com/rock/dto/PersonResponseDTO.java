package com.rock.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@Builder
@NoArgsConstructor
public class PersonResponseDTO {

	private long id;
	
	private String usernamer;
	
	private String password;
	
}
