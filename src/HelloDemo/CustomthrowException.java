package HelloDemo;

class NavinException extends Exception{
	public NavinException(String string) {
		super(string);
	}
}

public class CustomthrowException {

	public static void main(String[] args) {
		int i =12;
		int j=0;
		
		try {
			j=18/i;
			if(j==0) {
				throw new NavinException("I dont want to print zero");
			}
			System.out.println("THat is defaut output");
		}
		
		catch(NavinException e) {
			System.out.println("Hello World");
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


