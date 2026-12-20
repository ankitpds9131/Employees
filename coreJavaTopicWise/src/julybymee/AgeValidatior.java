package julybymee;

public class AgeValidatior {

	public void ageValidatior(int age) throws MyCustomException {
		if (age < 18) {
			System.out.println("age is minor");
		} else {
			System.out.println("age is major");
		}
	}

}
