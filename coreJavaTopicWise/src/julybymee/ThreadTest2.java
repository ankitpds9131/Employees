package julybymee;

public class ThreadTest2 {
	public static void main(String[] args) {
		
		Thread th1 = new Thread(()->{
			System.out.println("Th1 is running ");
		}
				);
		
		th1.start();
	}

}
