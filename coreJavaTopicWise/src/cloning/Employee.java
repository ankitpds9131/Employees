package cloning;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.ToString;

@AllArgsConstructor
@ToString
@Data
public class Employee implements Cloneable {
	private String name;
	private Address address;
	
	@Override
	protected Object clone() throws CloneNotSupportedException {
		
		Employee emp1 =(Employee) super.clone();
		Address oldAddress = emp1.getAddress();
		Address newAddress = (Address)oldAddress.clone();
		emp1.setAddress(newAddress);
		return emp1;
		
	}
	

}
