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
