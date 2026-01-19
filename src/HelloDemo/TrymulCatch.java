package HelloDemo;

public class TrymulCatch {

	public static void main(String[] args) {
		int i =1;
		int j=0;
		
		int nums[] = new int[5];
		String str= null;
		
		try {
			j =10/i;
			System.out.println(nums[0]+ nums[5]);
			System.out.println(str.length());
		}
        catch(ArithmeticException e) {
        	System.out.println("Something went wrong "+ e);
	}
       catch(ArrayIndexOutOfBoundsException e) {
    	   System.out.print("Stay in your limit");
       }
}
	
}