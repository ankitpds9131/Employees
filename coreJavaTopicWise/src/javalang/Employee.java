package javalang;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Employee {
	private int empId;
	private String empName;
	
	
	
	public int hashCode() {
		System.out.println("HashCode Method is called");
		return 10;
	}
	
	public boolean equals(Object obj) {
		 Employee emp1 = (Employee)obj;
		 System.out.println("to String method is called");
		 return this.empName.equals(emp1.getEmpName());
	}
	
	


}


