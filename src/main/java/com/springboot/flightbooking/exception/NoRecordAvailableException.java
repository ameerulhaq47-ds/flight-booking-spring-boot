package com.springboot.flightbooking.exception;

public class NoRecordAvailableException extends RuntimeException {
	public NoRecordAvailableException(String message) {
		super(message);
	}
}
