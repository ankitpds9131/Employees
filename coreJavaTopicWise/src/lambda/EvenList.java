package lambda;

import java.util.List;

public class EvenList {
	public static void main(String[] args) {
		List<Integer> listInt= List.of(2,3,4,5,1,9,10,15,20);
		listInt.stream().filter(i->i%2==0).forEach(i->System.out.println(i));
		System.out.println("Multiple of 10");
		listInt.stream().filter(i->i%10==0).forEach(i->System.out.println(i));
	}
	
	
	

}
