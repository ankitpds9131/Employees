package lambda;

public class Test02 {
	public static void main(String[] args) {
		Painter paint = new Painter();
		 Zen z = ()->System.out.println("This is Amar Painter");
		 paint.m1(z);
	}

}
