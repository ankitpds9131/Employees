package julybymee;

public class DeadLock1 {
	public static void main(String[] args) throws InterruptedException {

		final String resource1 = "A";
		final String resource2 = "B";

		Thread th1 = new Thread(() -> {
			synchronized (resource1) {
				System.out.println("Thread 1 : lock resource 1");

				synchronized (resource2) {
					System.out.println("Thread 1: lock resource 2");

				}

			}
		}

		);

		Thread th2 = new Thread(() -> {
			synchronized (resource1) {
				System.out.println("Thread 2: lock resource 1");

				synchronized (resource2) {
					System.out.println("Thread 2 : lock resource 2");

				}

			}
		});
		th1.sleep(100);
		th1.start();
		th2.sleep(50);
		th2.start();
	}

}
