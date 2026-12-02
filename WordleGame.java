public class WordleGame {
	private String secret;
	private String guess;
	private int guessesLeft;
	
	public WordleGame(String secret) {
		guess = "-----";
		guessesLeft = 6;
		this.secret = secret;
	}
	
	public int getGuessesLeft() {
		return guessesLeft;
	}
	
	public boolean isSolved() {
		if (guess.equals(secret)) {
			return true;
		}
		return false;
	}
	
	public boolean isOver() {
		return guessesLeft == 0 || isSolved();
	}
	
	public String guess(String word) {
		if (isOver()) {
			return "GAME OVER";
		}
		
		guess = word;
		String reveal = "";
		
		for (int i = 0; i < secret.length(); i++) {
			String c = guess.substring(i, i+1);
			int position = secret.indexOf(c);
			if (position == -1) {
				reveal += "-";
			} else {
				if (i == position) {
					reveal += "G";
				} else {
					reveal += "Y";
				}
			}
		}
		guessesLeft--;
		return reveal;
	}
}
