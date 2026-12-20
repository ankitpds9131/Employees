package lambda;

import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Squre {
	public static void main(String[] args) {
		List<Integer> listInt = List.of(1,2,3,4,5,6,7,8,9);
		Function<Integer, Integer> fun = num->num*num;
		List<Integer> collect = listInt.stream().map(fun).collect(Collectors.toList());
		System.out.println(collect);

		List<Integer> collect2 = listInt.stream().filter(x->x%2==0).collect(Collectors.toList());
		System.out.println("even number of given list is  "+ collect2);
		
		
		
	
	}

}
