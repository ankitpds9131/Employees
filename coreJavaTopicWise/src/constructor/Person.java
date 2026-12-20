package constructor;

public class Person {
	@Override
	public String toString() {
		return "Person [name=" + name + ", age=" + age + "]";
	}
	String name;
	int age;
	
	public Person() {
	System.out.println("This is one param constructor");
	}
	
	public Person(String name,int age) {
		this();
		this.name="Ram";
		this.age=10;
	
	}
	public Person(int age) {
		this.age=10;
	}

}
