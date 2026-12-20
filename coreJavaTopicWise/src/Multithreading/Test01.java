package Multithreading;

import java.util.Scanner;

public class Test01 {
	public static void main(String[] args) {
		Thread th1 = new Thread(Test01::sum);
		Thread th2 = new Thread(Test01::printTable);
		th1.start();
		th2.start();
		
	}
	public static void sum() {
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter Number of A");
		int a1 = scan.nextInt();
		System.out.println("Enter Number of B");
		int b1 = scan.nextInt();
		System.out.println("Total of "+(a1+b1));	
		
	}
	public static void printTable() {
		for(int i=0;i<10;i++) {
			System.err.println(5*i);
		}
	}

}
