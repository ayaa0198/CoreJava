package com.constructor.rays;

public class TestBankbyArray {
	
	public static void main(String []args) {
		
		Bank[] b=new Bank[3];
		
		b[0]= new HDFCbank();
		b[1]= new AXISbank();
		b[2]= new ICICIBank();
		
		loanEnquiry(b);
		
	}

	public static void loanEnquiry(Bank[] b) {
		for(int i=0;i<3;i++) {
			System.out.println(b[i].getName()+" "+b[i].intrestRate());
		}
		
	}

	
	
	
}
