package javalang;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TestToString {

	private Integer valueOfA;
	private Integer valueOfB;               //1010 valueOfA = 10
	                                               //valueOfB = 20
	
	
	public String toString() {
		return valueOfB+ " " + "ANKIT";
	}
	
	public static void main(String[] args) {
		
		TestToString obj1 = new TestToString();
		obj1.setValueOfA(10);
		obj1.setValueOfB(20);
		
		
		TestToString obj2 = new TestToString();
		obj2.setValueOfA(44);
		obj2.setValueOfB(664);
		
		
		System.out.println(obj2);
		
		
		
	}
	
}
