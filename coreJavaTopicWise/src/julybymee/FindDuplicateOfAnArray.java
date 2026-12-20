package julybymee;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class FindDuplicateOfAnArray {
	public static void main(String[] args) {

		List<Integer> asList = Arrays.asList(1, 2, 3, 4, 1, 2, 3, 4);
		Set<Integer> set = new HashSet<>();

		for (int num : asList) {
			set.add(num);
		}
		System.out.println(set);
	}

}
