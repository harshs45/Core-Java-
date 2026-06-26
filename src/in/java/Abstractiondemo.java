package in.java;

abstract class ATM {
	abstract void withdraw();
	
}
class HDFC extends ATM{
	void withdraw() {
		System.out.println("Money");
	}
}
 
public class Abstractiondemo {
   public static void main(String[] args) {
	ATM s= new HDFC();
	s.withdraw();
}
}
