package in.java;

public class Stringdemo {
	public static void main(String[] args) {
		String text = "Hello world";
		System.out.println("Orignal " + " "+ text);
		System.out.println("Length" + "" + text.length());
		System.out.println("UpperClass" + " "+ text.toUpperCase());
		System.out.println("Lowerase" + " " +text.toLowerCase());
		System.out.println("Charqacter at i is  "  + " "+ text.charAt(2));
		System.out.println("Contains" + text.contains("Hello"));
		System.out.println("Starts with hello" + " " +  text.startsWith("Hello"));
		
		String s1 = "Java";
		String s2 = "Java";
		System.out.println("Equals : " + s1.equals(s2));
		System.out.println("Equals Ignore case" + "JAVA".equalsIgnoreCase("java"));
		System.out.println("Replace " + text.replace("Hello",  "Kava"));
		System.out.println("is empty " + text.isEmpty());
		String spaces = "   java   ";
		System.out.println( "Trim :" + spaces.trim()  + " ");
		
		String fruits  = "Apple , mango , banana";
		String [] arr = fruits.split(",");
		
		for(String fruit : arr ) {
			System.out.println(fruit);
		
		}
		
		String joined = String.join("-",  "java" , "Python" , "C++");
		System.out.println("Join " + joined);
 	} 

}
