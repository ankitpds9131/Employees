package cloning;

public class ShallowTest {
	
	public static void main(String[] args) throws CloneNotSupportedException {
		
		Address add = new  Address("Deori", 464774);
		Employee emp1 = new Employee("Ram", add);
		
		Employee emp2 =(Employee)emp1.clone();
		
		System.out.println(emp2);
		
		emp1.getAddress().setCityName("Bhopal");
		System.out.println(emp1);
		System.out.println(emp2);
	}
	

}
