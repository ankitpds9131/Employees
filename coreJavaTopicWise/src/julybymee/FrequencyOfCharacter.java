package julybymee;

import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class FrequencyOfCharacter {
	
	public static void main(String[] args) {
		
		String s ="ramram";
		IntStream chars = s.chars();
		Map<Character, Long> collect = chars.mapToObj(x->(char)x).collect(Collectors.groupingBy(x->x, Collectors.counting()));
		System.out.println(collect);
	}

}
