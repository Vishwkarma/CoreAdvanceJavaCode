package HelloDem;
class A {
	public void show() {
		System.out.print("in show");
	}
	 class B {
		 public void config() {
				System.out.print("in config");
			}
	 }
}

public class InnerClass {
	
	public static void main() {
		A obj1= new A();
		obj1.show();
		
		A.B obj2 = obj1.new B();
		obj2.config();
	}
}
//
//	public static void main(String[] args) {
//		A obj1 = new A();
//		obj1.show();
////		obj1.config();//error
//		
////		A.B obj2 = new B();// here B is a part of A 
////		A.B obj2 = obj1.new B();
//		A.B obj2 = new A.B();
//		obj2.config();
//class A {
//	 int age;
//	 
//	 public void show() {
//		 System.out.println("in show");
//	 }
////	class B {
////		public void config() {
////			System.out.println("in config");
////		}
//	 
////	static class B {
////			public void config() {
////				System.out.println("in config");
////		}
////	}
////}
//	 
//	 class emp{
//		 int id = 10;
//		 String name= "Cheta";
//		 double salary= 100.00d\;
//	 }
//public class InnerClass {
//
//	public static void main(String[] args) {
//		A obj1 = new A();
//		obj1.show();
////		obj1.config();//error
//		
////		A.B obj2 = new B();// here B is a part of A 
////		A.B obj2 = obj1.new B();
//		A.B obj2 = new A.B();
//		obj2.config();
//		
//		emp e1 = new emp();
//		emp e2= new emp();
//		emp e3 = e2;
//	}
//
//}
