package in.java;
class GrandFather{
	public void plot() {
		System.out.println("%cr");
	}
	
}
class Father extends GrandFather{
	public void car() {
		System.out.println("BMW");
	}
}


public class Multiplein extends Father   {
    public static void main(String[] args) {
    	Multiplein kallu = new Multiplein();
    	kallu.car();
    	kallu.plot();
	}
}
