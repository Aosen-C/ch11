public class DiceLab {
	public static void main(String[] args) {
		Die die1 = new Die();
		Die die2 = new Die();
		Die die3 = new Die();
		Die die4 = new Die();
		Die die5 = new Die();
		
		// B1a
		int sum;
		int count = 0;
		int runs = 0;
	
		for (int i = 0; i < 1000; i++) {
			sum = die1.roll() + die2.roll();
			if (sum == 7) {
				count++;
			}
			runs++;
		}
		
		double percent = ((double) count / runs) * 100;
		System.out.println("B1a:");
		System.out.printf("Count: %d, Percentage: %.0f%%\n", count, percent);
		System.out.println();
		
		
		// B1b
		boolean isSame = die1.matches(die2) && die1.matches(die3) && die1.matches(die4) && die1.matches(die5);
		count = 0;
		
		while (!isSame) {
			die1.roll();
			die2.roll();
			die3.roll();
			die4.roll();
			die5.roll();
			
			count++;
			isSame = die1.matches(die2) && die1.matches(die3) && die1.matches(die4) && die1.matches(die5);
		}
		
		System.out.println("B1b");
		System.out.printf("Value: %d, Number of Rolls: %d\n", die1.getValue(), count);
		System.out.println();
		
		//B1c
		Die d20 = new Die(20);
		Die d6 = new Die();
		Die twod6 = new Die();
		
		int sum6 = 0;
		int count20 = 0;
		int count6 = 0;
		
		for (int i = 0; i < 10000; i++) {
			if (d20.roll() >= 15) {
				count20++;
			}
			
			sum6 = d6.roll() + twod6.roll();
			if (sum6 >= 9) {
				count6++;
			}
		}
		
		System.out.println("B1c");
		System.out.printf("d20 Count: %d, 2d6 Count: %d\n", count20, count6);
		System.out.println();
	}
}
