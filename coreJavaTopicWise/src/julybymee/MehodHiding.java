package julybymee;

/*When a static method is defined in a subclass with the same signature as a 
static method in the superclass, the subclass method hides the superclass method. 
This is called method hiding.**/

//Can we hide a non-static method? Why or why not?
//we can not hid non static method in java
//instance method are based on run time polymoprphisim

public class MehodHiding {
	public static void main(String[] args) {
		
		Vehicle v = new Car();
		v.run();

	}

}
