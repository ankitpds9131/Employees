package julybymee;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ListToUpperCase {
	public static void main(String[] args) {
		
		List<String> asList = Arrays.asList("ram","shyam","geeta");
		List<String> collect = asList.stream().map(x->x.toUpperCase()).collect(Collectors.toList());
		System.out.println(collect);
		
	}


}
