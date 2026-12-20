package javalang;

import java.util.HashSet;
import java.util.Set;

public class Test02 {
	public static void main(String[] args) {
		
		Employee e1 = new Employee(1,"Ram"); 
		Employee e2 = new  Employee(2,"Shyam");
		Employee e3 = new  Employee(2,"Shyam");
		
		
		Set<Employee>s1 = new HashSet<>();
		s1.add(e1);
		s1.add(e2);
		s1.add(e3);
		System.out.println(s1);
		
		
	}

}
