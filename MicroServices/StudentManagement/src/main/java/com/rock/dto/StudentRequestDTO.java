package com.rock.dto;

import lombok.Builder;

@Builder
public record StudentRequestDTO(String firstName,
		String lastName, String email,String phone) {

}
