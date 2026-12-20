package julybymee;

public class ReverseNumber {

	public static void main(String[] args) {

		int rev = 0;
		int num = 1234;

		while (num != 0) {

			int result = num % 10;
			rev = rev * 10 + result;
			num = num / 10;
		}
		System.out.println(rev);
	}

}
