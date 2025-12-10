package com.wipro.etr.util;

import java.util.Arrays;

public class InvalidUserException extends Exception {
   public InvalidUserException(String message) {
	   super(message);
   }
   @Override
   public String toString() {
	   return " InvalidUserException";
   }
}
