package com.codegnan.cards;

import java.util.ArrayList;
import java.util.Collections;

import com.codegnan.Exceptions1.InsufficientFundsException;
import com.codegnan.Exceptions1.InsufficientMachineBalanceException;
import com.codegnan.Exceptions1.InvalidAmountException;
import com.codegnan.Exceptions1.NotAOperatorException;
import com.codegnan.interfaces.IATMservice;

public class KotakDebitCard implements IATMservice{
String name;
long debitCardNumber;
double accountBalance;
int pinNumber;
ArrayList<String> statement;
final String type="user";
int chances;

	public KotakDebitCard(String name, long debitCardNumber, double accountBalance, int pinNumber) {
	//super();
		chances=3;
	this.name = name;
	this.debitCardNumber = debitCardNumber;
	this.accountBalance = accountBalance;
	this.pinNumber = pinNumber;
	statement=new ArrayList<>();
}

	@Override
	public String getUserType() throws NotAOperatorException {
		
		return type;
	}

	@Override
	public double withdrawAmount(double wthAmount)
			throws InsufficientFundsException, InsufficientMachineBalanceException, InvalidAmountException {
		if(wthAmount<=0) {
			throw new InvalidAmountException("You can enter zero amount"
		                                     +" to withdraw please enetr a valid amount");
		}else {
			if(wthAmount%100!=0) {
				throw new InvalidAmountException("Please withdraw multiples of 100.");
			}else {
				if(wthAmount>accountBalance) {
					throw new InsufficientFundsException("You cannot withdraw more than your account balance");
				}else {
					accountBalance-=wthAmount;
					statement.add("Debited"+wthAmount);	
					return wthAmount;}
			}
		}
		//return wthAmount;
	}

	@Override
	public void depositeAmount(double dptAmount) throws InvalidAmountException {
		if(dptAmount<=0 ||dptAmount%100!=0) {
			throw new InvalidAmountException("you can't deposite less than zero ruppees "
					+ "and deposite multiples of 100");
		}else {
			accountBalance+=dptAmount;
			statement.add("Credited: "+dptAmount);
		}
		
	}

	@Override
	public double chechAccountBalance() {
		return accountBalance;
	}

	@Override
	public void changePinNumber(int pinNumber) {
		this.pinNumber=pinNumber;
		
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
		--chances;
		
	}

	@Override
	public int getChances() {
		return chances;
	}

	@Override
	public void resetPinChances() {
		chances=3;
	}

	@Override
	public void generateMiniStatement() {
		int count=5;
		if(statement.size()==0) {
			System.out.println("There are no transactions happened");
			return;
		}
		System.out.println("=========== List 5 Transaction ==========");
		for(String trans:statement) {
			if(count==0) {
				break;
			}
			System.out.println(trans);
			count--;
		}
		//to get recent transactions first.
		Collections.reverse(statement);
	}

}