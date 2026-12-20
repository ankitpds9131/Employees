package constructor;

public class A {

	int x;
	int y;
	
	public A() {
		System.out.println("No param constructor");
	
	}
	
	public A(int x) {
		this.x = x;
	}
	
	
	
	public A(int x, int y) {
		this();
		this.x = x;
		this.y = x;
	}
	
}

