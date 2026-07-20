package com.rays.constructor;

public class AccConst {
	
	private String number;
	private String account;
	private double balance;
	
	public AccConst() {
		System.out.println("This is Default Constructor");
	}
	
	public AccConst(String number,String account,double balance) {
		
		this.number=number;
		this.account=account;
		this.balance=balance;
		
	}
	public String getNumber() {
		return number;
	}
	public String getaccount() {
		return account;
	}
	public double getbalance() {
		return balance;
	}

}
