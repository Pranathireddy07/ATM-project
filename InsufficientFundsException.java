package com.codegnan.Exceptions1;

public class InsufficientFundsException extends Exception{
	public InsufficientFundsException(String errorMsg) {
		super(errorMsg);
	}

}