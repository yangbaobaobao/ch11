public class TestHero {
    public static void main(String[] args) {
        System.out.println(Hero.getHeroCount());
        Hero aria = new Hero("Aria", 20, 6);
        Hero jon = new Hero("Jon", 30, 9);
        System.out.println(Hero.getHeroCount());
        System.out.println(aria.attack(jon));
        System.out.println(jon);
        jon.attack(aria);
        jon.attack(aria);
        System.out.println(aria);
        aria.heal(50);
        System.out.println(aria);
        jon.attack(aria);
        jon.attack(aria);
        jon.attack(aria);
        System.out.println(aria);
        System.out.println(aria.attack(jon));
        aria.heal(10);
        System.out.println(aria.isDefeated());
        System.out.println(jon.attack(jon));
    }
}

class Hero {
	private String name;
	private int maxHp = 0;
	private int health = 0;
	private int power = 0;
	private static int count = 0;
	
	public Hero(String name, int maxHp, int power) {
		this.name = name;
		this.maxHp = maxHp;
		this.power = power;
		this.health = maxHp;
		count++;
	}
	
	public static int getHeroCount() {
		return count;
	}
	
	public boolean attack(Hero target) {
		if (target == this || isDefeated()) return false;
		target.takeDamage(power);
		return true;
	}
	
	public String toString() {
		return name + (isDefeated() ? " [DEFEATED]" : ("[HP " + health + "/" + maxHp+"]"));
	}
	
	public void heal(int amount) {
		if (isDefeated()) return;
		health = Math.min(maxHp,health + amount);
	}
	
	public void takeDamage(int amount) {
		health = Math.max(0,health - amount);
	}
	
	public boolean isDefeated() {
		return health <= 0;
	}
	
	public String getName() {
		return name;
	}
	
	public int getHp() {
		return health;
	}
	
	public int getPower() {
		return power;
	}
}
