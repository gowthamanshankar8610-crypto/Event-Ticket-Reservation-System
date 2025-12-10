package com.wipro.etr.util;

public class EventFullException extends Exception{
	public EventFullException(String message) {
		super(message);
	}
	@Override
	public String toString() {
		return "EventFullException";
	}

}
