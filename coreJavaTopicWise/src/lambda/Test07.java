package lambda;

import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Test07 {
	public static void main(String[] args) {
		
		Employee emp1 = new Employee(10, "harshit", "Bhopal", "CS");
		Employee emp2 = new Employee(11, "ram", "Raisen", "CS");
		Employee emp3 = new Employee(12, "shyam", "Bhopal", "IT");
		Employee emp4 = new Employee(13, "Mohan", "Vidisha", "IT");
		
		var empList = List.of(emp1,emp2,emp3,emp4);
		
		Function<Employee, EmployeeEntity> fun = e-> {
		
			EmployeeEntity entity = new EmployeeEntity();
			
			entity.setEmpName(e.getEmpName());
			entity.setEmpCity(e.getEmpCity());
			entity.setEmpDepartment(e.getEmpDepartment());
			entity.setEmpid(e.getEmpid());
			
			return entity;
		};
		
		EmployeeEntity apply = fun.apply(emp1);
		
		List<EmployeeEntity> empEntityList = empList.stream().map(fun).collect(Collectors.toList());
		System.out.println(empEntityList);
		
		
	
		
		
	}

	
}
