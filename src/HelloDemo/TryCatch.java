package HelloDemo;

public class TryCatch {

	public static void main(String[] args) {
		
		try {
			int i=0;
			int j= 1/i;
			
			System.out.print("i");
		}catch(ArithmeticException e ){
			System.out.println("Something went wrong");
		
		}
		

	}

}
