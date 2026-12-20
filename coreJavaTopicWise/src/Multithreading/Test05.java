package Multithreading;

public class Test05 {
	public static void main(String[] args) {
		Task2 t1 = new Task2();
		Thread th1 = new Thread(t1);
		new Thread(t1).start();
		new Thread(t1).start();
		
		new Thread(t1).start();
		new Thread(t1).start();
		new Thread(t1).start();
		new Thread(t1).start();
		new Thread(t1).start();
		new Thread(t1).start();

		
		th1.start();
	}

}
