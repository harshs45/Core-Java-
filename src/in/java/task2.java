package in.java;

public class task2 {
     static int Square(int n ) {
	    return n*n;
	    
   }
     
     task2(String name){
    	 System.out.println(name);
    	 
     }
     task2(int a){
    	 if(a %2==0) {
    		 System.out.println("even");
    	 }else {
    		 System.out.println("odd");
    	 }
     }
     
     task2(){
    	 System.out.println("hello");
     }
     
     task2(String name , int salary){
    	 System.out.print(name);
    	 System.out.println(salary);
     }
     
     task2(int a , int b ){
    	 if(a>b) {
    		 System.out.println("a is  greater");
    	 }if(a==b) {
    		 System.out.println("Equal");
    	 }
    	 else {
    		 System.out.println("b is greater");
    	 }
     }
   
  public static void main(String[] args) {
	  System.out.println(Square(2));
	  task2 obj = new task2(2,3);
	 
	
}
}
