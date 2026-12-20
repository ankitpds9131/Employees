package julybymee;

public class Supplier {
	
	public static void main(String[] args) {
		java.util.function.Supplier<String> s = ()->"JAVA";
		String string = s.get();
		System.out.println(string);
	}

}
