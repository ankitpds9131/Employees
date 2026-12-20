package julybymee;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class Sum {
	
	public static void main(String[] args) {
		
		List<Integer> asList = Arrays.asList(1,2,3,4,5);
		
		Optional<Integer> reduce = asList.stream().reduce(Integer::sum);
		System.out.println(reduce);
	}

}
