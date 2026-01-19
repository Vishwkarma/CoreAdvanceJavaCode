package HelloDemo;

public class Throw {

	public static void main(String[] args) {
		int i =0;
		int j=0;
		
		try {
			j=18/i;
			if(j==0) {
				throw new ArithmeticException("I dont want to print zero");
			}
			System.out.println("THat is defaut output");
		}
		catch(ArithmeticException e) {
			j=18/1;
			System.out.print("Cannot divided by zero"+ e);
		}
		catch(Exception e) {
			System.out.print("Something went wrong .."+  e);
		}
		
		System.out.println(j);
		System.out.println("Bye");

	}

}
