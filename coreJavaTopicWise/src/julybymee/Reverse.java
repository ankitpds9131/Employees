package julybymee;

import java.util.Arrays;

public class Reverse {
	
	public static void main(String[] args) {
		String s = "Ram";
		String reverseString = reverseString(s);
		System.out.println(reverseString);
		
	}
	
	
	public static void swap(char []arr,int a,int b) {
		char temp = arr[a];
		arr[a]=arr[b];
		arr[b]=temp;
	}
	
	public static String reverseString(String str) {
		char[] charArray = str.toCharArray();
		int last = charArray.length-1;
		for(int i =0;i<charArray.length/2;i++) {
			swap(charArray, i, last--);
		}
		return Arrays.toString(charArray);
	}

}
