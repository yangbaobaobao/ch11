public class TestElevator {
    public static void main(String[] args) {
        Elevator lift = new Elevator(12);
        System.out.println(lift);
        System.out.println(lift.goTo(9));
        System.out.println(lift.goTo(4));
        System.out.println(lift.goTo(13));
        System.out.println(lift.goTo(4));
        System.out.println(lift);
        System.out.println(lift.getFloorsTravelled());
        lift.goTo(1);
        System.out.println(lift.getCurrentFloor() + " " + 
                           lift.getFloorsTravelled());
    }
}

class Elevator {
	private int topFloor = 1;
	private int floorsTravelled = 0;
	private int floor = 1;
	public Elevator(int topFloor) {
		this.topFloor = topFloor;
	}
	
	public boolean goTo(int floor) {
		if (this.floor == floor) return false;
		if (!(floor >= 1 && floor <= topFloor)) return false;
		floorsTravelled = Math.abs(this.floor - floor);
		this.floor = floor;
		return true;
	}
	
	public String toString() {
		return ("Floor " + floor + " of " + topFloor);
	}
	
	public int getFloorsTravelled() {
		return floorsTravelled;
	}
	
	public int getCurrentFloor() {
		return floor;
	}
}
