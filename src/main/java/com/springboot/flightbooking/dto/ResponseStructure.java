package com.springboot.flightbooking.dto;

import java.util.Optional;

import com.springboot.flightbooking.entity.Flight;

import lombok.Data;

@Data
public class ResponseStructure<T> {
	private int statusCode;
	private String message;
	private T data;
}
