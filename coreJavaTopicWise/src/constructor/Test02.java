package constructor;

public class Test02 {
	public static void main(String[] args) {
		Person p = new Person(10);
		System.out.println(p.age);
		Person p1 = new Person("",10);
		
		System.out.println(p1);
	}
	

}
