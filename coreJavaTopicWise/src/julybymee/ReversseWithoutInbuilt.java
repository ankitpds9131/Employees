package julybymee;

import java.util.ArrayList;

public class ReversseWithoutInbuilt {

	public static void main(String[] args) {

		int arr[] = { 1, 2, 3, 4, 5 };

		ArrayList<Integer> original = new ArrayList<>();
	
		ArrayList<Integer> reverse = new ArrayList<>();

		for (int num : arr) {
			original.add(num);

		}
		for (int i = original.size() - 1; i >= 0; i--) {
			reverse.add(original.get(i));
		}
		System.out.println(reverse);
	}

}
