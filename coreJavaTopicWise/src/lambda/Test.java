package lambda;

import java.util.List;
import java.util.Scanner;
import java.util.function.Consumer;
import java.util.function.Predicate;

public class Test {
	public static void main(String[] args) {
		

		List<String> listString = List.of("Ashish","Ram","Rahul","Ankit");
		
		
		
		

		
		listString.stream().filter(s->s.startsWith("A")).forEach(s->System.out.println(s));
		
		
		List<Integer> listInt = List.of(12,12,3,3,4,4,5,97,5,6,6,6,6);
		
	

		listInt.stream().filter(i->i%2==0).forEach(i->System.out.println(i));
		
		
		


		
		
	}

}
