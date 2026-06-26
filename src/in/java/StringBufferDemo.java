package in.java;

public class StringBufferDemo {

	public static void main(String[] args) {
		StringBuilder sd = new StringBuilder("Java ");
		sd.append("prigramming");
		System.out.println(sd);
		sd.insert(0 , "Learn ");
		sd.replace(6, 10, "core");
		sd.delete(0, 6);
		sd.reverse();
		System.out.println(sd);
	}
}
