package overriding;

public class Test02 {
	
	public static void main(String[] args) {
		Vehicle v1 = new Vehicle();
		Car car = new Car();
		car.start();
		v1.start();
	}

}
