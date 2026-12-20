package generic;

import java.util.ArrayList;
import java.util.List;

public class Test05 {
	public static void main(String[] args) {
		Student s1 = new Student();
		s1.setId(10);
		s1.setName("amit");
		Student s2 = new Student();
		s2.setId(11);
		s2.setName("arman");
		Student s3 = new Student();
		s3.setId(12);
		s3.setName("Ram");
		
		List<Student> s = new ArrayList<>();
		s.add(s1);
		s.add(s2);
		s.add(s3);

		
		System.out.println(s);
		
		List<Student> l= new ArrayList<>();
		for(Student r:s) {
			if(r.getName().startsWith("a")) {
				l.add(r);
			}
			
			
		}
		
		
		
		
		List<Student> t= new ArrayList<>();
		for(Student u: s) {
			if (u.getId()%2==0) {
				t.add(u);
			}
		}
		System.out.println(t);
			
		System.out.println(l);
		
		List<String> y= new ArrayList<>();
		for (Student k:s) {
			y.add(k.getName());
		}
		System.out.println(y);
		
		List<Integer> i = new ArrayList<>();
		for (Student j:s) {
			i.add(j.getId());
			
		}
		System.out.println(i);
		List <StudentEntity> listEntity = new ArrayList<>();
		for(Student dto :s) {
			StudentEntity entity = new StudentEntity();
			entity.setId(dto.getId());
			entity.setName(dto.getName());
			listEntity.add(entity);
		}
		System.out.println(listEntity);

	}
	 

}

