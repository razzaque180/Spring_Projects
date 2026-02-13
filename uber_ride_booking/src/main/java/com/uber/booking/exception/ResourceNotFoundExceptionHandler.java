package com.uber.booking.exception;

public class ResourceNotFoundExceptionHandler extends RuntimeException{

	public ResourceNotFoundExceptionHandler(String _message)
	{
		super(_message);
	}
}
