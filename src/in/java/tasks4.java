package in.java;
//class  Employee{
//	private int id;
//	private String name ;
//	public int getId() {
//		return id;
//	}
//	public void setId(int id) {
//		this.id = id;
//	}
//	public String getName() {
//		return name;
//	}
//	public void setName(String name) {
//		this.name = name;
//	}
//	public int getSalary() {
//		return salary;
//	}
//	public void setSalary(int salary) {
//		this.salary = salary;
//	}
//	private  int salary;
//	
//}
//
//public class tasks4 {
//public static void main(String[] args) {
//	Employee f = new Employee();
//	f.getId();
//	f.getName();
//	f.getSalary();
//	f.setId(2);
//	f.setName("harsh");
//	f.setSalary(23456);
//	System.out.println(f.getName());
//	System.out.println(f.getId());
//	System.out.println(f.getSalary());
//	
//}
//}

// METHOD OVERLOADING 
//class AreaCal {
//	 void area(int side) {
//		System.out.println(side*side);
//	}
//	 void area(int l,int b) {
//		System.out.println(l*b);
//	}
//}
//
//public class tasks4{
//		
//	public static void main(String[] args) {
//		AreaCal c = new AreaCal();
//		c.area(2);
//		c.area(2, 4);
//		
//	}
//	
//	
//	
//}



//class Employee{
//	void work() {
//		System.out.println("Emp");
//	}
//}
//class developer extends Employee{
//	void work() {
//		System.out.println("Dev");
//	}
//}
//public class tasks4{
//	
//public static void main(String[] args) {
//	Employee r = new developer();
//	r.work();
//
//	
//	
//}
//
//
//}


//abstract class payment{
//	abstract void pay();
//}
//class  upi extends payment{
//	void pay() {
//		System.out.println("Implementd");
//	}
//	
//	
//}
//public class tasks4{
//	
//public static void main(String[] args) {
//	payment n = new upi  ();
//n.pay();
//
//	
//	
//}
//
//
//}

abstract class notification{
	abstract  void sendMsg() ;
	
}
class Email extends notification{
	void sendMsg(){
		System.out.println("noti");
	}
	
}
class tmail extends notification {
	void sendMsg(){
		System.out.println("email");
	}
	
}
public class tasks4{
	
public static void main(String[] args) {
	tmail f= new tmail();
	f.sendMsg();
	Email  e = new  Email();
	e.sendMsg();
	
	
	


	
	
}


}