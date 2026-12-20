package julybymee;

import java.util.Map;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Anagram {
	
	public static void main(String[] args) {
		
		String s1 = "tea";
		String s2 = "ate";
		
		Map<Character, Long> collect1 = s1.chars().mapToObj(x->(char)x).collect(Collectors.groupingBy(x->x, Collectors.counting()));
		
		Map<Character, Long> collect2 = s2.chars().mapToObj(x->(char)x).collect(Collectors.groupingBy(x->x, Collectors.counting()));
		
		System.out.println(collect1.equals(collect2)? "Word is anagram": "word is not anagram");
	}

}
