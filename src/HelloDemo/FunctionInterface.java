package HelloDemo;

//interface Aa {
//     void show();
//}
//
//class Bb implements Aa {
//	public void show() {
//		System.out.println("in show");
//	}
//}
//
//public class FunctionInterface {
//
//	public static void main(String[] args) {
//		Aa obj = new Bb() ;
//		obj.show();
//
//	}
//
//}  Functional Interface : only one methos 
//Other we create a with the help of anonymous inner class 
interface Aa {
  void show();
}


public class FunctionInterface {

public static void main(String[] args) {
	Aa obj = new Aa() {
	
		public void show() {
			System.out.println("in A show");
		         }
		
	   };
	   
	   obj.show();
   }
}


