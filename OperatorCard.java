package com.codegnan.cards;

import com.codegnan.Exceptions1.InsufficientFundsException;
import com.codegnan.Exceptions1.InsufficientMachineBalanceException;
import com.codegnan.Exceptions1.InvalidAmountException;
import com.codegnan.Exceptions1.NotAOperatorException;
import com.codegnan.interfaces.IATMservice;

public class OperatorCard  implements IATMservice{
	private int pinNumber;
	private long id;
	private String name;
	private final String type="operator";
	
	public OperatorCard(long l, long id, String name) {
		super();
		this.pinNumber = pinNumber;
		this.id = id;
		this.name = name;
	}
	@Override
	public String getUserType() throws NotAOperatorException {
		// TODO Auto-generated method stub
		return type;
	}
	@Override
	public double withdrawAmount(double wthAmount)
			throws InvalidAmountException, InsufficientFundsException, InsufficientMachineBalanceException {
		// TODO Auto-generated method stub
		return 0;
	}
	@Override
	public void depositeAmount(double dptAmount) throws InvalidAmountException {
	
		
	}
	@Override
	public double chechAccountBalance() {
		
		return 0;
	}
	@Override
	public void changePinNumber(int pinNumber) {
		
		
	}
	@Override
	public int getPinNumber() {
		
		return pinNumber;
	}
	@Override
	public String getUserName() {
		
		return name;
	}
	@Override
	public void decreaseChances() {
		
	}
	@Override
	public int getChances() {
		// TODO Auto-generated method stub
		return 0;
	}
	@Override
	public void resetPinChances() {	
		
	}
	@Override
	public void generateMiniStatement() {
		
	}

}
