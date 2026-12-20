package julybymee;

import java.util.stream.IntStream;

public class Count {
	public static void main(String[] args) {

		int count = 0;
		String s = "Rami is a hero";
		s.replace(" ", "");
		char[] charArray = s.toCharArray();

		for (int i = 0; i < charArray.length; i++) {
			count++;
		}
		System.out.println(count);

	}

}
