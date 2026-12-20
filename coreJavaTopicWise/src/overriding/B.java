package overriding;

public class B extends A{
	
	public static void main(String[] args) {
		
		
		
		
		B b = new B();
		b.ankit();
		
	}
	
	
	public void ankit() {
		m1();
	}
	
	
	@Override
	public void m1() {
		System.out.println("From B class");
	}

}
