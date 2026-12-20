package lambda;

import java.util.List;

public class Test03 {
	public static void main(String[] args) {
		List<Integer> listInt= List.of(11,22,2,3,2,5,6,8,10);
		listInt.stream().filter(i->i%2==0).forEach(i-> System.out.println(i));
	}

}
