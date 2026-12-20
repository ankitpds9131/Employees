package overriding;

public class Dog extends Animal{

	@Override
	void eat() {

		System.out.println("Dog Eating");
	}
	
	
	static void dring() {
		System.out.println("Dog Drink");
	}
	
}
