class DiceLab {
    public static void main(String[] args) {
    Die die1 = new Die(6);
    Die die2 = new Die(6);
    int j = 0;
        for (int i = 0; i < 1000; i++) {
			if (die1.roll() + die2.roll() == 7) {
				j++;
			}
		}
		System.out.println("Chance:" + j/1000.0);
		j = 0;
		die1 = new Die(5);
		die2 = new Die(5);
		Die die3 = new Die(5);
		Die die4 = new Die(5);
		Die die5 = new Die(5);
			while(true) {
				j++;
				if (die1.roll() == die2.roll() && die2.roll() == die3.roll() && die3.roll() == die4.roll() && die4.roll() == die5.roll()) {
					break;
				}
			}
			System.out.println("After " + j);
		Die d20 = new Die(20);
		Die d6 = new Die(20);
		int a = 0;
		int b = 0;
		for (int i = 0; i < 10000; i++) {
			if (d20.roll() >= 15) a++;
			if ((d6.roll() + d6.roll()) >= 9) b++;
		}
		System.out.println((a>b) ? "d20" : "2d6");
		}
    }

class Die {
    private int sides;
    private int value;

    /** Makes a die with the given number of sides and rolls it once. */
    public Die(int sides) {
        this.sides = sides;
        roll();
    }

    /** Makes a standard six-sided die and rolls it once. */
    public Die() {
        sides = 6;
        roll();
    }

    /** Rolls the die and returns the new face value (1 to sides). */
    public int roll() {
        value = (int) (Math.random() * sides) + 1;
        return value;
    }

    public int getValue() { return value; }
    public int getSides() { return sides; }

    /** Returns true if this die shows the same value as other. */
    public boolean matches(Die other) {
        return value == other.value;
    }

    public String toString() {
        return "d" + sides + " showing " + value;
    }
}
