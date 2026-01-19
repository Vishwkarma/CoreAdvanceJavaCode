//package HelloDem;
//
//class X {
//	 public void show() {
//		 System.out.println("In A Show");
//	 }
// } 
////  class Y extends X {
////	  public void show() {
////			 System.out.println("In B Show");
////		 }
//  
//public class AnonymousInnerClass {
//
//	public static void main(String[] args) {
//		 X obj = new X()
//		 {
//			 public void show() {
//				 System.out.println("in New show");
//			 }
//		 };//Annonyamous Inner class 
//		 obj.show();
//	}
//
//}
package HelloDem;

abstract class X {
	 public abstract void show() ;
	 public abstract void  config();
 } 
//  class Y extends X {
//	  public void show() {
//			 System.out.println("In B Show");
//		 }
  
public class AnonymousInnerClass {

	public static void main(String[] args) {
		 X obj = new X()
		 {
			 public void show() {
				 System.out.println("in New show");
			 }
		 
	          public void config() {
					 System.out.println("In a Config");
				 }
			 
		 };//Annonyamous Inner class 
		 obj.show();
		 obj.config();
	}

}
