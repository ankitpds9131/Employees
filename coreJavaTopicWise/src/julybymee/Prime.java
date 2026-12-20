package julybymee;

import java.util.Scanner;

public class Prime {
	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);
		System.out.println("Enter a number");
		int num = scan.nextInt();

		boolean isPrime = true;
		for (int i = 2; i <= num; i++) {
			if (num % i == 0) {
				isPrime = false;

			}
			System.out.println(isPrime ? "number is prime " : "number is not prime");
		}

	}

}
