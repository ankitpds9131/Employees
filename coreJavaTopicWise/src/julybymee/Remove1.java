package julybymee;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Remove1 {

	public static void main(String[] args) {

		Set<Character> set = new LinkedHashSet<>();

		String s = "raam";

		IntStream chars = s.chars();
		List<Character> collect = chars.mapToObj(x -> (char) x).collect(Collectors.toList());
		System.out.println(collect);
		
		
		for(char c :collect) {
			set.add(c);
		}
		
		System.out.println(set);

	}
}
