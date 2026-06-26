package in.java;
class FuelLoading  extends Thread{
	public void run () {
		System.out.println("Fuel loading started");
		try {
			Thread.sleep(3000);
			System.out.println("Fuel loadin gcompleted ");
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}

class weatheCheck extends Thread{
	public void run() {
		System.out.println("Cheacking weather" );
		try {
			Thread.sleep(3000);
			System.out.println("Weather okk");
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
}
class launching extends Thread {
	public void run() {
		System.out.println("Launching");
		try {
			Thread.sleep(3000);
			for(int i = 3; i >= 0;i--) {
				System.out.println(i);
				Thread.sleep(3000);
			}
			
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}

class launced extends  Thread {
	public  void run() {
		System.out.println("Sucess");
	}
	
}




public class Rocket {
	public static void main(String[] args) {
		FuelLoading t1 = new FuelLoading();
		weatheCheck t2 = new weatheCheck();
		launching t3 = new launching();
		launced t4 = new launced();
		
		t1.run();
		t2.run();
		t3.run();
		t4.run();
		
	}

}
