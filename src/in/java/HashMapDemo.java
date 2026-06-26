package in.java;

import java.util.HashMap;
import java.util.LinkedHashMap;

public class HashMapDemo {
	public static void main(String[] args) {
		HashMap<Integer, String> s = new LinkedHashMap<Integer, String>();
		s.put(1, "Kallu");
		s.put(2, "Bhuru");
		s.put(6, "Harsh");
		s.put(4, "Av");
		System.out.println(s);
		
	}

}
