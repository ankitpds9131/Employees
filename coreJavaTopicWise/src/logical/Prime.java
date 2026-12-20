package logical;

public class Prime {

	public static void main(String[] args) {

			System.out.println(isPrime(9));
		
	}

	public static boolean isPrime(int num) {
	
		if(num==1 || num == 2) {
			return true;
		}
		
		for(int i=3;i<num;i++) {
			if(num%i==0) {
				return false;
			}
		}
		
		return true;
		
		
	}

}
