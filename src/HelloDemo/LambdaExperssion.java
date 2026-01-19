package HelloDemo;

@FunctionalInterface 
interface A {
	void show(int a);
}
public class LambdaExperssion {

	public static void main(String[] args) {
//		A obj1 = ()-> {
////				System.out.println("System hai ")
//			
//		};
//		//other way 
//		A obj1 = () ->  
//		{
//				System.out.println("System hai ");		
//	   
//                   }
//		;
		
		
		A obj1 = (a) ->  System.out.println("System hai ye bhi "+ a);		
	   
            obj1.show(5);
		}
	
}
	
        