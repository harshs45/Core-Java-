package in.java;

//class Calculator {
//	// overloading 
////	public void add(int a , int b) {
////		System.out.println(a+b);
////	}
////	public void add(int a , int b,int c) {
////		System.out.println(a+b+c);
////	}
//	
//	
//
//}

class women{
	public void work() {
		System.out.println("Hello");
	}
}
	
	class men extends women{
		public void work() {
			System.out.println("men");
		}
	}
		
	

public class poly {
public static void main(String[] args) {
	//Calculator v = new Calculator();
	men w = new men() ;
	w.work();
	
}
}
