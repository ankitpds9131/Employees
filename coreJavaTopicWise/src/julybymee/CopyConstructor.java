package julybymee;

public class CopyConstructor {
	
	public static void main(String[] args) {
		
		Student s1 = new Student(1, "ankit");
		Student s2 = new Student(s1);
		System.out.println(s2);
		
	}

}
