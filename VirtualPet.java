public class VirtualPet {
	private String name;
	private int hunger;
	private int happiness;
	
	// constructor methods
	public VirtualPet(String name) {
		this.name = name;
		hunger = 5;
		happiness = 5;
	}
	
	public VirtualPet(String name, int hunger, int happiness) {
		this.name = name;
		this.hunger = hunger;
		this.happiness = happiness;
	}
	
	// accessor methods
	public String getName() {
		return name;
	}
	
	public int getHunger() {
		return hunger;
	}
	
	public int getHappiness() {
		return happiness;
	}
	
	public boolean isHappy() {
		if (happiness >= 7 && hunger <= 4) {
			return true;
		}
		return false;
	}
	
	public String toString() {
		return String.format("%s (hunger %d, happines %d)", name, hunger, happiness);
	}
	
	// mutator methods
	public void feed() {
		if (hunger >= 3) {
			hunger -= 3;
		} else {
			hunger = 0;
		}
	}
	
	public void play() {
		if (hunger < 10) {
			hunger++;
		}
		if (happiness <= 8) {
			happiness += 2;
		} else {
			happiness = 10;
		}
	}
	
}
