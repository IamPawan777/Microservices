package com.example.demo.exception;

public class ResourceNotFountException extends RuntimeException {
	public ResourceNotFountException() {
		super("Resource not found on server");
	}
	
	public ResourceNotFountException(String msg) {
		super(msg);
	}
}
