package com.wipro.etr.util;

public class EventNotFoundException extends Exception {
	public EventNotFoundException(String message) {
		super(message);
	}
	@Override
	public String toString() {
		return "EventNotFoundException";
	}
	

}
