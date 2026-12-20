package julybymee;

public class TryCatch {

	public static void main(String[] args) {

		int x = 10;
		int y = 0;

		try {
			int c = x / y;
		} catch (Exception e) {
			e.printStackTrace();
		}finally {
			System.out.println("change division number");
		}
	}

}
