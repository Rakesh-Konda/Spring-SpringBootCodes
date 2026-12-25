package com.rock.dto;


import java.time.LocalDateTime;

public record ErrorResponseDTO  (int status, String message, LocalDateTime time){

}
