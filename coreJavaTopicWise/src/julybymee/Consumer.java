package julybymee;

public class Consumer {
	
	public static void main(String[] args) {
		
		java.util.function.Consumer<Integer> c = x->System.out.println(x);
		c.accept(10);
	}

}
