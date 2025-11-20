package com.codegnan.interfaces;

import com.codegnan.Exceptions1.InvalidAmountException;
import com.codegnan.Exceptions1.InsufficientFundsException;
import com.codegnan.Exceptions1.InsufficientMachineBalanceException;
import com.codegnan.Exceptions1.NotAOperatorException;

public interface IATMservice {
//to get the user type whether the user is operator or normal user.
	public abstract String getUserType()throws NotAOperatorException;
	//to withdraw an amount
	//1)will throw InvalidException if the amount is not a valid denomination.
	//2)will throw insufficientBalanceException if the customer has Insufficient balance.
	public abstract double withdrawAmount(double wthAmount)throws InvalidAmountException,InsufficientFundsException,InsufficientMachineBalanceException ;
	public abstract void depositeAmount(double dptAmount) throws InvalidAmountException;
	public abstract double chechAccountBalance();
	public abstract void changePinNumber(int pinNumber);
	public abstract int getPinNumber();
	//to get user name.
	public abstract String getUserName();
	//to get the number of chances while user enter the wrong pin number.
	public abstract void decreaseChances();
	//to get the chances of pin number
	public abstract int getChances();
	//to reset the pin number chances by bank operator.
	public abstract void resetPinChances();
	//to get the mini statement of an account.
	public abstract void generateMiniStatement();
	
	
}