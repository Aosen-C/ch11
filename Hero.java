public class Hero {
	private String name;
	private int maxHP;
	private int power;
	private static int heroCount = 0;
	private int HP;
	
	public Hero(String name, int maxHP, int power) {
		this.name = name;
		this.maxHP = maxHP;
		this.power = power;
		HP = maxHP;
		heroCount++;
	}
	
	public String getName() {
		return name;
	}
	
	public int getHP() {
		return HP;
	}
	
	public int getPower() {
		return power;
	}
	
	public static int getHeroCount() {
		return heroCount;
	}
	
	public boolean isDefeated() {
		return HP == 0;
	}
	
	public void takeDamage(int amount) {
		if (HP < amount) {
			HP = 0;
		} else {
			HP = HP - amount;
		}
	}
	
	public void heal(int amount) {
		if (HP == 0) {
			return;
		} else if (maxHP < HP + amount) {
			HP = maxHP;
			return;
		}
		HP = HP + amount;
	}
	
	public boolean attack(Hero target) {
		if (HP == 0 || target.HP == 0 || this == target) {
			return false;
		}
		if (target.HP < this.power) {
			target.HP = 0;
			return true;
		}
		target.HP = target.HP - this.power;
		return true;
	}
	
	public String toString() {
		if (HP == 0) {
			return String.format("%s [DEFEATED]",name);
		}
		return String.format("%s [HP %d/%d]", name, HP, maxHP);
	}
}
