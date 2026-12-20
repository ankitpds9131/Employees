package julybymee;

public class EqualsAndEqualOperator {
	// What is the difference between == and .equals() in Java

	/*
	 * In java difference between equal and == operator is that equal is use for
	 * content Compare and == operator is used for referenceCompare
	 **/

	public static void main(String[] args) {

		String s1 = "Ram";
		
		String s2 = "Ram";

		String s3 = "Ram";

		String s4 = "Anand";
		
		String s7 = new String("Ram");

		System.out.println(s1.equals(s2));

		System.out.println(s1 == s2);

		String s5 = new String("Sita");

		String s6 = new String("Sita");

		System.out.println(s3 == s4);

		System.out.println(s5 == s6);

		System.out.println(s5.equals(s6));
		
		System.out.println(s1==s7);

	}

}
