package Basic;

public class TestCalculator {
	
	public static void main(String[] args) {
		
		String opr="+";
		int a=10;
		int b=20;
		
		switch(opr){
		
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
	}

}
