package julybymee;

public class ThreadTest {
	public static void main(String[] args) {
		
		MyRunnable m = new MyRunnable();
		Thread th = new Thread(m);
		th.start();
	}

}
