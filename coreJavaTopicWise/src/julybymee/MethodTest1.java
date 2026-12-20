 package julybymee;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class MethodTest1 {
	
	//Write a program to convert a list of strings to uppercase using method reference.
	public static void main(String[] args) {
		
		List<String> asList = Arrays.asList("ram","shyam","sita");
		Stream<String> stream = asList.stream();
		Stream<String> map = stream.map(String::toUpperCase);
		List<String> collect = map.collect(Collectors.toList());
		System.out.println(collect);
		
	}

}
