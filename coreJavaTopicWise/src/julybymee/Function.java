package julybymee;

public class Function {
	
	public static void main(String[] args) {
		
		java.util.function.Function<String, Integer> f = x->x.length();
		Integer apply = f.apply("RAMSEETA");
		System.out.println(apply);
	}

}
