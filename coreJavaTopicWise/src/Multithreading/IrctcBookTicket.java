package Multithreading;

public class IrctcBookTicket {
	public int avilableseat=10;
	
	public synchronized void bookTicket() {
		avilableseat--;
		System.out.println("available seat is "+ avilableseat);
	}
	
	

}
