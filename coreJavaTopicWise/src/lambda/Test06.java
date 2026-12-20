package lambda;

import java.util.function.Function;

public class Test06 {

	public static void main(String[] args) {
		Function<Employee, String> f = e -> e.getEmpName();
		
		
		Employee emp = new Employee(10, "Lokesh", "Bhopal", "CS");
		String apply = f.apply(emp);
		System.out.println(apply);
	}
}
