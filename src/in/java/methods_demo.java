package in.java;

public class methods_demo {
    public void siri(int a ,int b ) {
    	System.out.println("hi");
    	System.out.println(a+b);
    }
    static void evenOdd(int n ) {
    	if(n%2==0) {
    		System.out.println("Even");
    	}
    	else {
    		System.out.println("odd");
    	}
    }
    public static void main(String args []) {
    	methods_demo obj = new  methods_demo();
    	obj.siri(3,5);
    	evenOdd(5);
    	
    	
    }
}
