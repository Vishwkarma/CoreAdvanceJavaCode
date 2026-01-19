package HelloDemo;
//class Aaa {
//	public void show() {
//		try {
//			Class.forName("ThrowsException");
//		}
//		catch(ClassNotFoundException e) {
////			System.out.println("Not able to find the exception");
//			System.out.println("exception");
//		}
//	}
//}
//
//public class ThrowsException {
//   static {
//		System.out.println("Loaded...");
//   }
//	public static void main(String[] args) {
//		Aaa obj = new Aaa();
//		obj.show();
//     
//	}
//
//}

//Suppose do not want to use try catch then we use throws

class Aaa {
public void show() throws ClassNotFoundException {
	Class.forName("ThrowsException");
//	try {
//		Class.forName("ThrowsException");
//	}
//	catch(ClassNotFoundException e) {
////		System.out.println("Not able to find the exception");
//		System.out.println("exception");
//	}
}
}

public class ThrowsException {
static {
	System.out.println("Loaded...");
}
}
//public static void main(String[] args) throws  ClassNotFoundException {
//	Aaa obj = new Aaa();
//	obj.show();
// 
//}  jVM works here here is error exception handling 
//public static void main(String[] args) {
//	public static void main() {
////		A obj = new A();
//	
//		try {
////			obj.show();
//		} catch(ClassNotFoundException e) {
//			e.printStackTrace();
//		}
	
