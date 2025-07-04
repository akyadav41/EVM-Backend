package com.evs.vote.exception;

import org.springframework.web.bind.annotation.RestControllerAdvice;


public class InvalidVoteException extends RuntimeException{
	public InvalidVoteException(String s) {
		super(s);
	}
}
