package Multithreading;

public class Task2 implements Runnable{
	
	IrctcBookTicket ir = new IrctcBookTicket();

	@Override
	public void run() {
		System.out.println("Task2 is running");
		ir.bookTicket();
		
		
	}

}
