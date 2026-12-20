package multiLevelInheritance;

import Multithreading.Main;
import Multithreading.MyTask1;
import Multithreading.MyTask2;

public class Test02 {
	public static void main(String[] args) {
		
		MyTask1 m1 = new MyTask1();
		
		Thread th1 = new Thread(m1);
		
		MyTask2 m2 = new MyTask2();
		
		Thread th2 = new Thread(m2);
		
		th1.start();
		th2.start();
		
		
	}

}
