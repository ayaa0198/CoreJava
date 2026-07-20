package Basic;

import java.util.Scanner;

public class TestScanner {
	
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter the First Number:");
		int a =sc.nextInt();
		
		System.out.println("Enter the Second 10Number:");
		int b=sc.nextInt();
		
		System.out.println("Your First int is:"+a);
		System.out.println("Your Second int is:"+b);
		
		System.out.println("Select your Operator...(+,-,/,%,*) ");
		
		String opr=sc.next();
		
		switch (opr) {
		
		case"+":
			System.out.println("Addition is :"+(a+b));
		break;
			
		case"-":
			System.out.println("Subtractionis :"+(a-b));
		break;
		
		case"/":
			System.out.println("Divisio is :"+(a/b));
		break;
		
		case"%":
			System.out.println("MOD is :"+(a%b));
		break;
		}
		
		sc.close();
		
	}
	
}
