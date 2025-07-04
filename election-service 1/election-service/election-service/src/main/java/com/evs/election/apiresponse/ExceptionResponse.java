package com.evs.election.apiresponse;

import org.springframework.context.annotation.Scope;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
@Component
@Scope("prototype")
public class ExceptionResponse {
	
	HttpStatus statusCode;
	String message;

}
