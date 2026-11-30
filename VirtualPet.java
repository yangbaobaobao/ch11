import java.util.*;

class Main {
    public static void main(String[] args) {
        VirtualPet mochi = new VirtualPet("Ethanol");
        VirtualPet rex = new VirtualPet("Mr Chungus", 9, 9);
        System.out.println(mochi);
        System.out.println(rex.isHappy());
        mochi.play();
        mochi.play();
        System.out.println(mochi);
        mochi.feed();
        mochi.feed();
        mochi.feed();
        System.out.println(mochi.getHunger());
        System.out.println(mochi.isHappy());
        rex.play();
        rex.play();
        System.out.println(rex);
    }
}

class VirtualPet {
	private String name;
	private int hunger = 0;
	private int happiness = 0;
	VirtualPet(String name){
		this.name = name;
	}
	VirtualPet(String name, int hunger, int happiness){
		this.name = name;
		this.hunger = hunger;
		this.happiness = happiness;
	}

    public void feed() {
        hunger = Math.max(0, hunger-3);
    }

    public void play() {
        hunger = Math.min(10, hunger+1);
        happiness = Math.min(10, happiness+1);
    }

    public boolean isHappy() {
        return (happiness >= 7 && hunger <= 4);
    }

    public String toString() {
        return (name + " (hunger " + hunger + ", happiness " + happiness + ")");
    }

    public String getName() {
        return name;
    }

    public int getHunger() {
        return hunger;
    }

    public int getHappiness() {
        return happiness;
    }
    
}
