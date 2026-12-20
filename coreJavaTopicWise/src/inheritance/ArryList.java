package inheritance;

import java.util.ArrayList;
import java.util.List;

public class ArryList {
	

	public static void main(String[] args) {
		List<String> listString = List.of("Ram","Rohan","Sohan","Rohit");
		List<String> nameStart= new ArrayList<>();
		
		for(String s: listString) {
			if(s.startsWith("R")) {
				nameStart.add(s);
				
			}			
			
		}
		System.out.println(nameStart);
	}

}
