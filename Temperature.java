public class Temperature {
	private double celsius;
	
	public Temperature(double celsius) {
		this.celsius = celsius;
	}
	
	public static Temperature fromFahrenheit(double fahrenheit) {
		double celsius = (fahrenheit - 32) * (5.0/9.0);
		return new Temperature(celsius);
	}
	
	public double getCelsius() {
		return celsius;
	}
	
	public double getFahrenheit() {
		return celsius * (9.0/5.0) + 32;
	}
	
	public boolean isFreezing() {
		if (celsius < 0) {
			return true;
		}
		return false;
	}
	
	public boolean warmerThan(Temperature other) {
		if (this.celsius > other.celsius) {
			return true;
		}
		return false;
	}
	
	public void warm(double n) {
		celsius += n;
	} 
	
	public String toString() {
		return celsius + " " + "C";
	}
	
	public boolean equals(Temperature other) {
		return this.celsius == other.celsius;
	}

}
