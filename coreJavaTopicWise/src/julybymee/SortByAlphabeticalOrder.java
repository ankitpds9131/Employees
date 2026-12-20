package julybymee;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class SortByAlphabeticalOrder {
	
	public static void main(String[] args) {
		
		List<String> asList = Arrays.asList("d","f","a");
		List<String> collect = asList.stream().sorted().collect(Collectors.toList());
		System.out.println(collect);
	}

}
