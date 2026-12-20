package StringHandling;

import java.util.Arrays;

public class Test {
	public static void main(String[] args) {
		String s1 = new String("Ankit");
		String s2 = new String ("Ankit");
		
		System.out.println(s1==s2);
		
		String s3= "Ankit";
		String s4= "Ankit";
		System.out.println(s3 == s4);
		
		System.out.println(s1.equals(s4));
		System.out.println(s1.hashCode());
		System.out.println(s2.hashCode());
		String s5 = "8819050506,Ankit,E,Male";
		String[] split = s5.split(",");
		System.out.println(Arrays.toString(split));
		
		
		System.out.println(split[0]);
		
		
		
		
	}

}
