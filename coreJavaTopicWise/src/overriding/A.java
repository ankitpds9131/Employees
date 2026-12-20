package overriding;

public class A {

	@Override
	public String toString() {
		System.out.println("This is method overriding");
		return "Overriding toString method from parent (Object) to child(A) ";
	}
	
	
	public static void main(String[] args) {
		A a = new A();
		System.out.println(a);
	}
	
	
	public void m1() {
	System.out.println("From A class");
	}
	
}
