public class TestWordle {
    public static void main(String[] args) {
        WordleGame game = new WordleGame("CRANE");
        System.out.println(game.guess("SLATE"));
        System.out.println(game.guess("TRACE"));
        System.out.println(game.guess("NACRE"));
        System.out.println(game.getGuessesLeft());
        System.out.println(game.isOver());
        System.out.println(game.guess("CRANE"));
        System.out.println(game.isSolved() + " " + game.isOver());
        System.out.println(game.guess("ABOUT"));
        System.out.println(game.getGuessesLeft());

        WordleGame hard = new WordleGame("JAZZY");
        for (int i = 0; i < 6; i++) {
            hard.guess("PIZZA");
        }
        System.out.println(hard.guess("JAZZY"));
        System.out.println(hard.isSolved());
    }
}

class WordleGame {
	private String word;
	private int guessesLeft = 6;
	private boolean isSolved = false;
	
	WordleGame(String word) {
		this.word = word;
	}
	
	public String guess(String word) {
		if (isOver()) return "GAME OVER";
        if (word.length() != 5) return "WORD MUST BE 5 CHAR";
        char[] in = word.toCharArray();
        char[] ans = this.word.toCharArray();
        String out = "";
        for (int i = 0; i < in.length; i++) {
            if (in[i] == ans[i]) out += "G";
            else if (this.word.contains(in[i] + "")) out += "Y";
            else out += "-";
        }
        guessesLeft--;
		for (char c : out.toCharArray()) {
            if (c != 'G')
                return out;
        }
        isSolved = true;
        return out;
	}
	
	public int getGuessesLeft() {
		return guessesLeft;
	}
	
	public boolean isOver() {
		return (isSolved || getGuessesLeft() == 0);
	}
	
	public boolean isSolved() {
		return isSolved;
	}
}
