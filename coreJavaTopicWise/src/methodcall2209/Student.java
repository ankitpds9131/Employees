package methodcall2209;

public class Student {

	int x;
	int y;
	
	public void m1(Student s) {
		x = x+1;
		y = y+1;
		
		s.x = s.x+1;
		s.y = s.y+1;
	}
	
	
	public static void main(String[] args) {
		Student s = new Student();
		
	}
	
}
