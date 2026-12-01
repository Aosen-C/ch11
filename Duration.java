public class Duration {
	private int hours;
	private int minutes;
	private int seconds;
	
	private void Normalize() {
		if (seconds > 59) {
			minutes += seconds / 60;
			seconds = seconds % 60;
			
		}
		
		if (minutes > 59) {
			hours += minutes / 60;
			minutes = minutes % 60;
			
		}
	}
	
	public Duration(int hours, int minutes, int seconds) {
		this.hours = hours;
		this.minutes = minutes;
		this.seconds = seconds;
		
		Normalize();
	}
	
	public Duration(int totalSeconds) {
		seconds = totalSeconds;
		hours = 0;
		minutes = 0;
		Normalize();
	}
	
	public int getHours() {
		return hours;
	}
	
	public int getMinutes() {
		return minutes;
	}
	
	public int getSeconds() {
		return seconds;
	}
	
	public int getTotalSeconds() {
		int totalSeconds = 0;
		totalSeconds += hours * 60 * 60;
		totalSeconds += minutes * 60;
		totalSeconds += seconds;
		return totalSeconds;
	}
	
	public Duration add (Duration other) {
		int newHours = hours + other.hours;
		int newMinutes = minutes + other.minutes;
		int newSeconds = seconds + other.seconds;
		return new Duration(newHours, newMinutes, newSeconds);
	}
	
	public void increment(int secs) {
		seconds += secs;
		Normalize();
	}
	
	public boolean equals(Duration other) {
		int d1 = this.getTotalSeconds();
		int d2 = other.getTotalSeconds();
		
		if(d1 == d2) {
			return true;
		}
		return false;
	}
	
	public String toString() {
		return String.format("%d:%02d:%02d", hours, minutes, seconds);
	}
}
