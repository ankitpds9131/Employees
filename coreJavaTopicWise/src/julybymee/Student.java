package julybymee;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.ToString;

@AllArgsConstructor
@Data
@ToString
public class Student {
	private int id;
	private String name;

	Student(Student s) {
		this.id = s.id;
		this.name = s.name;

	}

}
