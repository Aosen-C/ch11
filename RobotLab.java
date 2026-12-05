public class RobotLab {
	public static void moveTo(Robot r, int targetX, int targetY) {
		int distanceX = targetX - r.getX();
		int distanceY = targetY - r.getY();
		
		if (r.getHeading() == "E") {
			r.turnLeft();
		} else if (r.getHeading() == "S") {
			r.turnRight();
			r.turnRight();
		} else if (r.getHeading() == "W") {
			r.turnRight();
		}
		
		if (distanceX >= 0) {
			r.turnRight();
			r.forward(Math.abs(distanceX));
			r.turnLeft();
		} else {
			r.turnLeft();
			r.forward(Math.abs(distanceX));
			r.turnRight();
		}
		
		if (distanceY >= 0) {
			r.forward(Math.abs(distanceY));
		} else {
			r.turnRight();
			r.turnRight();
			r.forward(Math.abs(distanceY));
			r.turnLeft();
			r.turnLeft();
		}
	}
	
	public static void main(String[] args) {
		// B2b
		Robot r = new Robot("Falco", 0, 0);
		for (int i = 0; i < 4; i++) {
			r.forward(5);
			r.turnRight();
		}
		System.out.println("B2b");
		System.out.printf("%s, Distance Travelled: %d\n", r, r.getDistanceTravelled());
		System.out.println();
		
		// B2c
		Robot r2 = new Robot("Eren", 1, 1);
		
		moveTo(r2, -4, -7);
		System.out.println("B2c");
		System.out.printf("%s, Distance Travelled: %d\n", r2, r2.getDistanceTravelled());
		
		moveTo(r2, 0, 0);
		System.out.printf("%s, Distance Travelled: %d\n", r2, r2.getDistanceTravelled());
		System.out.println();
		
		// B2d
		Robot r0 = new Robot("Erwin", 0, 0);
		Robot r3 = new Robot("Levi", 0, 0);
		
		int i = 1;
		while (r3.distanceTo(r0) <= 20) {
			r3.forward(i);
			r3.turnRight();
			i++;
		}
		
		System.out.println("B2d");
		System.out.printf("%s, Distance Travelled: %d\n", r3, r3.getDistanceTravelled());
		System.out.println();
	}
}
