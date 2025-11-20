package com.codegnan.Exceptions1;

public class InvalidCardException extends Exception {
	public InvalidCardException(String errorMsg) {
		super(errorMsg);
	}

}