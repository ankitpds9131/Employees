package julybymee;
//same method name but different arguments that is called method overloading
public class MethodOverloading {
	
	public static void main(String[] args) {
		long l = add(10, 20);
		
		System.out.println(l);
		
		
	}
	
	public static long add(int a,int b) {
		return a+b;
	}
	
	public static double add(double a,double b) {
		return a+b;
	}

}
