package in.java;

import java.util.HashSet;
import java.util.LinkedHashSet;

public class HashSetDemo {
	public static void main(String[] args) {
		HashSet<String> students = new LinkedHashSet<String>();
		students.add("Kallu");
		students.add("Bhuru");
		students.add("Dimmple");
		students.add("allu");
		students.add("ballu");
		students.add("Klu");
		students.add("u");
		students.add("Ku");
		System.out.println(students);
		
	}

}
