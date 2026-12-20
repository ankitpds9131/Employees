package lambda;

import java.util.List;

public class Test05 {
	public static void main(String[] args) {
		Employee E1 = new Employee(1, "Amit", "Bhopal", "cs");
		Employee E2 = new Employee(1, "Amit", "Bhopal", "it");
		Employee E3 = new Employee(1, "Amit", "jabalpur", "bs");
		Employee E4 = new Employee(1, "Amit", "Indore", "ss");
		Employee E5 = new Employee(1, "Amit", "Raisen", "cds");
		
		List<Employee> listEmployee = List.of(E1,E2,E3,E4,E5);
		listEmployee.stream().filter(s->s.getEmpCity().startsWith("B")).forEach(System.out::println);
	}

}
