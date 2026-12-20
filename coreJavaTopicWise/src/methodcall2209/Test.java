package methodcall2209;

public class Test {


	public static void main(String[] args) {
		
	
		A a = new A();
		
		a.m1();
		
		System.out.println("A.x : "+a.x);
		System.out.println("A.y : "+a.y);
	
		A obj2 = new A();
		a.m1(obj2);
		
		System.out.println("A.x : "+a.x);
		System.out.println("A.y : "+a.y);
		
		obj2.m1();
		
		System.out.println("A.x : "+obj2.x);
		System.out.println("A.y : "+obj2.y);
		
		
		obj2.m1(a);
		System.out.println("A.x : " + a.x);
		System.out.println("A.y :" + a.y);
		
		
		
	}
}
