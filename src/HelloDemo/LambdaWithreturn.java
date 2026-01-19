package HelloDemo;

//@FunctionalInterface 
//interface Ax {
//	
//	void show();
//	
//}
//public class LambdaWithreturn {
//
//	public static void main(String[] args) {
//		Ax obj1 = () -> System.out.print("Hello Ai");
//		obj1.show();
//
//	}
//
//}

//@FunctionalInterface 
//interface Ax {
//	
//	int Add(int a , int b) ;
//		
//	};
//	
//
//public class LambdaWithreturn {
//
//	public static void main(String[] args) {
//		Ax obj1 = new Ax()
//			{
//				public int Add(int a,int b) {
//					return a+b;
//					
//				}
//			
//		};
//		
//		System.out.println(obj1.Add(100,200));
//
//	}
//
//}

@FunctionalInterface 
interface Ax {
	
	int Add(int a , int b) ;
		
	};
	

public class LambdaWithreturn {

	public static void main(String[] args) {
		Ax obj1 =( a, b) ->  a+b;
					
		System.out.println(obj1.Add(100,200));

	}

}
