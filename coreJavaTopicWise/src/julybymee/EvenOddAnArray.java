package julybymee;

public class EvenOddAnArray {
	
	public static void main(String[] args) {
		
		int arr[]= {1,2,3,4};
		
		int countEven =0;
		int countOdd =0;
		
		for (int num :arr) {
			if(num%2==0) {
				countEven++;
			}else {
				countOdd++;
			}
		}
		System.out.println(countEven);
		System.out.println(countOdd);
	}

}
