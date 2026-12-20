package julybymee;

import java.util.HashMap;
import java.util.Map;

public class Pair {
	
	public static void main(String[] args) {
		
		String s ="RamRam";
		char[] character = s.toCharArray();
		
		Map<Character, Integer>map = new HashMap<>();
		
		for(char ch:character) {
			if(map.containsKey(ch)) {
				map.put(ch,map.get(ch)+1);
			}else {
				map.put(ch, 1);
			}
		}
		
		for(Map.Entry<Character, Integer> entry:map.entrySet()) {
			System.out.println(entry.getValue()+entry.getValue());
		}
		
		
	}

}
