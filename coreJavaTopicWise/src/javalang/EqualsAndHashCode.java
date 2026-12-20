package javalang;

import java.util.HashSet;
import java.util.Set;

public class EqualsAndHashCode {

	
	public static void main(String[] args) {
		
		//1,2,3,4,5,6,6,3,2,1,2,1,2,3,1,33
		
		
		Student s1 = new Student(1,"Rohit");
		Student s2 = new Student(2,"Rohan");
		Student s3 = new Student(2,"Rohan");

		
		Set<Student> set1 = new HashSet<>();
		set1.add(s1);
		set1.add(s2);
		set1.add(s3);
		
		
		System.out.println(set1);
		
		
	}
}
