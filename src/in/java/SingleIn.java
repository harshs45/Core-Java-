package in.java;


	class Dad{
		public  void House() {
			System.out.println("1cr");
		}
	public void car() {
		System.out.println("Sonet");
	}
	
	 class mom extends Dad{
		
	}
	}
	public class SingleIn extends Dad {

	public static void main(String[] args) {
		SingleIn Harsh = new SingleIn();
		Harsh.car();
		Harsh.House();
  
	}

}
