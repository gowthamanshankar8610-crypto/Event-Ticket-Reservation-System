package com.wipro.etr.util;

public class BookingOperationException extends Exception{
	public BookingOperationException(String message) {
		super(message);
	}
	@Override
	public String toString() {
		return "BookingOperationException";
	}

}
