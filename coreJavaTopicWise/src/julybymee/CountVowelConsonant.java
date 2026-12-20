package julybymee;

public class CountVowelConsonant {
	public static void main(String[] args) {
		
		String s ="Ram";
		int vowelCount =0;
		int consonantCount =0;
		
		for(int i=0;i<s.length();i++) {
			char charAt = s.charAt(i);
			if(charAt=='a'||charAt=='e'||charAt=='i'||charAt=='o'||charAt=='u') {
				vowelCount++;
			}else {
				consonantCount++;
			}
		}
		System.out.println("vowel is "+ vowelCount);
		System.out.println("consonant is "+ consonantCount);
		
		
	}

}
