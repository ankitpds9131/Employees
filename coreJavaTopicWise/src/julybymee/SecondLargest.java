package julybymee;

public class SecondLargest {

	public static int secondLargest(int[] arr) {
		int firstl = 0;
		int secondl = 0;

		for (int i = 0; i < arr.length; i++) {
			if (firstl < arr[i]) {
				secondl = firstl;
				firstl = arr[i];
			} else if (secondl < arr[i]) {
				secondl = arr[i];
			}

		}
		return secondl;

	}
	
	public static void main(String[] args) {
		int arr []= {1,2,3,4};
		int secondLargest = secondLargest(arr);
		System.out.println(secondLargest);
	}

}
