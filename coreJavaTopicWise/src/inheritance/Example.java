package inheritance;

public class Example {
	static int a = 10;
	int x = 20;
	
	public static void main(String[] args) {
		
	}
	
static class Sample extends Example{
	static int a = 50;
	int x =60;
	void m1() {
		
		System.out.println(a+" "+ x);
		System.out.println(this.a+" "+ this.x);
		System.out.println(super.a+" "+ super.x);
		
	}
}

class Test12{
	public static void main(String[] args) {
		Sample s1 = new Sample();
		s1.m1();
	}
	
}
}
