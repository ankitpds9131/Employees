package julybymee;

public class Singleton {

	private static Singleton instance;

	Singleton() {
		System.out.println("Call From Singleton ");
	}

	public static Singleton getInstance() {
		if (instance == null) {
			instance = new Singleton();
		}
		return instance;
	}

	public void show() {
		System.out.println("Call fom show method");
	}

}
