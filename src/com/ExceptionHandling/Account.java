package com.ExceptionHandling;

public class Account {

	private double balance;
	
	public Account(double balance) {
		this.balance=balance;
	}
	public void witdraw(double amount) throws Exception {
		if(balance>this.balance) {
			throw new Exception();
			
		}else {
			balance=balance-amount;
			System.out.println("Balance:" +balance);
		}
	}
	
	
}
