package julybymee;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class NameStartsWithA {
	
	public static void main(String[] args) {
		
		List<String> asList = Arrays.asList("Ankit","Arjun","Anant","Shivay","Ram");
		Long collect = asList.stream().filter(x->x.startsWith("A")).collect(Collectors.counting());
		System.out.println(collect);
	}

}
