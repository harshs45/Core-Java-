package in.java;

import java.util.Stack;

public class StackDemo {
	public static void main(String[] args) {
		Stack<String> book = new Stack<String>();
		book.push("Java");
		book.push("Python");
		book.push("C++");
		System.out.println("Books" + book);
		System.out.println("Top book" + book.peek());
		System.out.println("Removeed book" + book.pop());
		System.out.println("Remaining book" + book);
	}

}
