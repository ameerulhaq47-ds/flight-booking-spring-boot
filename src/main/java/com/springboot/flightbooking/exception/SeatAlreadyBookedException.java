package com.springboot.flightbooking.exception;

public class SeatAlreadyBookedException extends RuntimeException {
	public SeatAlreadyBookedException(String message) {
		super(message);
	}
}
