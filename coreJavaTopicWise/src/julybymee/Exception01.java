package julybymee;

import java.io.IOException;

public class Exception01 {
	
	public static void main(String[] args) {
		
		int age =19;
		if(age<18) {
			throw new ArithmeticException("age is minor");
		}
		System.out.println("major age");
		
	}

}
