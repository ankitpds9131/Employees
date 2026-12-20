package julybymee;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.stream.Collectors;

public class AcendingDecending {
	
	public static void main(String[] args) {
		
		Integer arr[]= {2,3,4,1,10,5};
		
		Arrays.sort(arr);
		
		System.out.println(Arrays.toString(arr));
		
		
		
		Arrays.sort(arr);
		
		Arrays.sort(arr,Collections.reverseOrder());
		
		System.out.println(Arrays.toString(arr));
	}

}
