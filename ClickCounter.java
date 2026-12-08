public class ClickCounter {
	private int maxCount;
	private int counts;
	
	public ClickCounter(int n) {
		maxCount = n;
		counts = 0;
	}
	
	public int getCount() {
		return counts;
	}
	
	public boolean isFull() {
		if (counts == maxCount) {
			return true;
		}
		return false;
	}
	
	public void click() {
		if (counts < maxCount) {
			counts++;
		}
	}
	
	public void reset() {
		counts = 0;
	}
	
	public String toString() {
		return String.format("Count: %d/%d", counts, maxCount);
	}
}
