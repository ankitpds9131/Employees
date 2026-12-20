package overriding;

public class ShriHari extends BhojUniversity{

	
	public static void main(String[] args) {
		
		ShriHari shriHari = new ShriHari();
		BhojResultGenerator generator = new BhojResultGenerator();
		generator.showCollageScore(shriHari);
		
	}
	
	@Override
	public double generateScore() {
		
		return 5.9;
	}
	
}
