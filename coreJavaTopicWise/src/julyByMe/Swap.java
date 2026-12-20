package julyByMe;

import java.util.Scanner;

public class Swap {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter the value of A");
		int a = scan.nextInt();
		System.out.println("Enter the value of B");
		int b = scan.nextInt();
		
		
		a=a+b;
		
		b=a-b;
		System.out.println("after swaping value of b is"+b);
		a=a-b;
		System.out.println("after swaping value of a is"+a);
		
	}

}
