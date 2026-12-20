package julybymee;

public class ExceptionTest {
	
	public static void main(String[] args) throws MyCustomException {
		
		AgeValidatior age  = new AgeValidatior();
		age.ageValidatior(19);
	}

}
