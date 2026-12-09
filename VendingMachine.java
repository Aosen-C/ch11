public class VendingMachine {
	private String name;
	private int numLeft;
	private int credits;
	private int cost;
	private static int totalSold;
	
	public VendingMachine(String name, int numLeft, int cost) {
		this.name = name;
		this.numLeft = numLeft;
		this.cost = cost;
	}
	
	public boolean insert(int amount) {
		if (numLeft == 0) {
			return false;
		}
		credits += amount;
		return true;
	}
	
	public int getCredit() {
		return credits;
	}
	
	public int purchase() {
		if (credits < cost || numLeft == 0) {
			return -1;
		}
		int temp = credits - cost;
		credits = 0;
		numLeft--;
		totalSold++;
		return temp;
	}
	
	public int cancel() {
		int temp = credits;
		credits = 0;
		return temp;
	}
	
	public boolean isSoldOut() {
		return numLeft == 0;
	}
	
	
	public static int getTotalSold() {
		return totalSold;
	}
	
	public String toString() {
		return String.format("%s: %d left @ %dc, credit %dc", name, numLeft, cost, credits);
	}
}
