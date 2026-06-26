package in.java;
class student {
	private String name ;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	private int age;
	
}

public class encapsulation {
	public static void main(String[] args) {
		 student  b = new student();
		   b.setName("Harsh");
		   b.setAge(23);
		   System.out.println(b.getAge());
		   System.out.println(b.getName());
	}
  
   
}
