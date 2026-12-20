package julybymee;

public class RemoveDuplicateWords {
	public static void main(String[] args) {

		String s = "Raam";

		char[] charArray = s.toCharArray();
		
		int count =0;
		
		boolean isPresent =true;

		for (int i = 0; i < charArray.length; i++) {
			for (char ch : charArray) {
				if(ch<charArray[i]) {
					ch=charArray[i];
					count++;
				}
				
			}
			System.out.println(count);


		}

	}

}
