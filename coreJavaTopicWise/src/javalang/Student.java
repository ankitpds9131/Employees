package javalang;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class Student {

	private int studentId;
	private String studentName;
	
	
	public int hashCode() {
		System.out.println("HashCode method called");
		return studentId;
	}
	
	public boolean equals(Object obj) {
		
		Student sObj = (Student)obj;
		System.out.println("to String method is called");
		return this.studentName.equals(sObj.getStudentName());
		
	}
	
	
	
}
