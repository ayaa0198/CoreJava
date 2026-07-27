package com.ExceptionHandling;

public class ExceptionTryCatch {
	
	public static void main(String[] args) {
		
		int a = 0;
		int b = 10;
		
		try {
		int c=b/a;
		
		System.out.println("Division is:"+c);
		}
		catch(ArithmeticException e){
		
		System.out.println("exception:"+e.getMessage());
		
		}
		System.out.println("Programe is Finished");
		
	}

}
