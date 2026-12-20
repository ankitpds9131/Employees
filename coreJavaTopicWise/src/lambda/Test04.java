package lambda;

import java.util.List;
import java.util.stream.Collectors;

public class Test04 {

	public static void main(String[] args) {
		
		Student s1= new Student(10);
		Student s2= new Student(11);
		Student s3= new Student(12);
		Student s4= new Student(13);
		Student s5= new Student(14);
		
		var studentList = List.of(s1,s2,s3,s4,s5);
		
		//var listDouble = List.of(12.4,43.4,11.2,50.1,11.6,2.1);
		//listDouble.stream().filter(num->num<20).forEach(System.out::println);
		List<Student> rollNumbers = studentList.stream()
		.filter(s->s.getRollNumber()%2==0)
		.collect(Collectors.toList());
		
	}
	
}
