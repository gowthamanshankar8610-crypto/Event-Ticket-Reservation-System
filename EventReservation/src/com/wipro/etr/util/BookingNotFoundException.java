package com.wipro.etr.util;

public class BookingNotFoundException extends Exception {
 public BookingNotFoundException(String msg) {
		super(msg);
	}
	@Override
	public String toString() {
		return "BookingNotFoundException";
	}

}
