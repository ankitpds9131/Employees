package lambda;

public class Student {

	
	int rollNumber;
	
	@Override
	public String toString() {
		return "Student [rollNumber=" + rollNumber + "]";
	}

	public Student(int rollNumber) {
		this.rollNumber = rollNumber;
		
	}
	
	public int getRollNumber() {
		return rollNumber;
	}

	public void setRollNumber(int rollNumber) {
		this.rollNumber = rollNumber;
	}

	public void m1(Pen pen) {
		pen.writing();
	}
	
}
