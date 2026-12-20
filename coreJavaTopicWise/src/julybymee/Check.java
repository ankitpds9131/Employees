package julybymee;

import java.util.function.Predicate;

public class Check {
	public static void main(String[] args) {
		
		String s ="Ankit";
		Predicate<String> p = x->x.startsWith("A");
		System.out.println(p.test(s));
	}

}
