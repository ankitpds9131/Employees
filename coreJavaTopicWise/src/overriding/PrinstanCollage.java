package overriding;

public class PrinstanCollage extends BhojUniversity{

	public static void main(String[] args) {
		
		PrinstanCollage p = new PrinstanCollage();
		BhojResultGenerator generator = new BhojResultGenerator();
		generator.showCollageScore(p);
		
	}
	
	@Override
	public double generateScore() {
	
		return 8.0;
	}
	
	
}
