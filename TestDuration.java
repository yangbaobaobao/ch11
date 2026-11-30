public class TestDuration {
    public static void main(String[] args) {
        Duration song = new Duration(0, 3, 45);
        Duration movie = new Duration(2, 5, 9);
        Duration odd = new Duration(0, 90, 75);
        System.out.println(song);
        System.out.println(movie);
        System.out.println(odd);
        System.out.println(odd.getTotalSeconds());
        Duration both = song.add(movie);
        System.out.println(both);
        System.out.println(song);
        song.increment(20);
        System.out.println(song);
        Duration a = new Duration(3600);
        Duration b = new Duration(0, 60, 0);
        System.out.println(a.equals(b));
        System.out.println(a == b);
    }
}

class Duration {
	private int hours = 0;
	private int minutes = 0;
	private int seconds = 0;
	
	private int totalSeconds = 0;
	
	public Duration(int hr, int min, int sec) {
		this.totalSeconds = hr*3600 + min*60 + sec;
		normalize();
	}
	
	public Duration(int totalSeconds) {
		this.totalSeconds = totalSeconds;
		normalize();
	}
	
	public Duration add(Duration other) {
		return new Duration(other.getTotalSeconds());
	}
	
	public boolean equals(Duration other) {
		return other.getTotalSeconds() == totalSeconds;
	}
	
	public String toString() {
		return hours + ":" + ((minutes > 9) ? "" : "0") + minutes + ":" + ((seconds > 9) ? "" : "0") + seconds;
	}
	
	public void increment(int secs) {
		totalSeconds += secs;
		normalize();
	}
	
	private void normalize() {
		hours = totalSeconds / 3600;
		minutes = (totalSeconds % 3600) / 60;
		seconds = (totalSeconds % 3600) % 60;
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
		return hours*3600 + minutes*60 + seconds;
	}
}
