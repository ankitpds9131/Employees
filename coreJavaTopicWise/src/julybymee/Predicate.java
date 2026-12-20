package julybymee;

import java.util.Scanner;

public class Predicate {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter Any Number");
		int num = scan.nextInt();

		java.util.function.Predicate<Integer> p = x -> x % 2 == 0;
		boolean test = p.test(num);
		System.out.println(test);

	}

}
