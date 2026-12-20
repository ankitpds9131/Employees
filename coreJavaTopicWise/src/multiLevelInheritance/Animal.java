package multiLevelInheritance;

class Animal {
	void eat() {
		System.out.println("Animal is eating");
	}
}

class Dog extends Animal {
	void bark() {
		System.out.println("dog is barking");
	}
}

class A extends Dog {
	void Weep() {
		System.out.println("Dog is weeping");
	}
}

class MultilevelInheritance {
	public static void main(String[] args) {
		A a = new A();
		a.eat();
		a.bark();
		a.Weep();

	}
}
