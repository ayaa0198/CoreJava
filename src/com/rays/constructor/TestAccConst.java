package com.rays.constructor;

public class TestAccConst {
	
	public static void main(String[] args) {
		
		AccConst a1 = new AccConst("12345","Saving",5000.0);
		
		System.out.println(a1.getNumber());
		System.out.println(a1.getaccount());
		System.out.println(a1.getbalance());

	}

}
