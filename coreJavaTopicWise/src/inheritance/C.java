package inheritance;

import java.util.Scanner;

public class C extends B{
	public C() {
		System.out.println("This is c");
	}
	public static void main(String[] args) {
		
		A a = new B();
		
		boolean b = a instanceof B;
		System.out.println(b);
		
	}

}
