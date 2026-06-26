package in.java;


class  boil extends Thread {
	public  void run() {
		System.out.println("water is  boiling ");
		try {
			Thread.sleep(3000);
			System.out.println("Boiled");
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
}
class  heatMilk extends Thread{
	public void run() {
		System.out.println("milk is heatig ");
		try {
			Thread.sleep(3000);
			System.out.println("Heated");
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
}
class Grind extends Thread {
	public void run() {
		System.out.println("Grinding ");
		try {
			Thread.sleep(3000);
			System.out.println("Grinded");
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
 
public class CofeeMachine {
	public static void main(String[] args) {
		boil t1 = new boil();
		heatMilk t2 = new heatMilk();
		Grind t3 = new Grind();
		t1.run();
		t2.run();
		t3.run();
	}

}
