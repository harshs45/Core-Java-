package in.java;
interface  MM1{
	void withdraw();
	void pay();
}
class axis implements MM1{
	public  void withdraw() {
		System.out.println("Money");
	}
	public void pay() {
		System.out.println("ff");
	}
}

public class interfacedemo {
	public static void main(String[] args) {
		axis a = new axis ();
		a.withdraw();
		a.pay();
		
	}

}
