package com.codegnan.Exceptions1;

public class InsufficientMachineBalanceException extends Exception {
	public InsufficientMachineBalanceException(String errorMsg) {
		super(errorMsg);
	}

}