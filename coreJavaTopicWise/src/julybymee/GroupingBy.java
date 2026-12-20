package julybymee;

import java.util.Map;
import java.util.stream.Collectors;

public class GroupingBy {
	
	public static void main(String[] args) {
		
		String s = " programming ";
		
		Map<Character, Long> collect = s.chars().mapToObj(x->(char)x).collect(Collectors.groupingBy(x->x, Collectors.counting()));
		System.out.println(collect);
		
	}

}
