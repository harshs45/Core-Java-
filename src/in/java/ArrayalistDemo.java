package in.java;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Vector;

public class ArrayalistDemo {
	public static void main(String[] args) {
		ArrayList<String> Student = new ArrayList <String>() ;
		
		Student.add("kALLLU");
		Student.add("Bhuru");
		System.out.println(Student);
		
		LinkedList<Integer>  rooNo = new LinkedList<Integer>();
		rooNo.add(10);
		rooNo.add(20);
		rooNo.add(30);
		System.out.println(rooNo);
		
		Vector<String> names = new Vector<String>();
		names.add("Kallu");
		names.add("DDH");
		System.out.println(names);
		
		
	}

}

