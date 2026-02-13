package com.uber.booking.exception;




public class ResourceAlreadyExistHandler extends RuntimeException{

	public ResourceAlreadyExistHandler(String _message) {
		super(_message);
	}
}
