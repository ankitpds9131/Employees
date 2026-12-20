package generic;

public class Test {
	public static void main(String[] args) {
		Sim<Integer> sim =s-> System.out.println(s);
		sim.call(10);
	}
	

}
