package com.codegnan.Exceptions1;

public class IncorrectPinLimitReachException extends Exception {
	public IncorrectPinLimitReachException(String errorMsg) {
		super(errorMsg);
	}

}