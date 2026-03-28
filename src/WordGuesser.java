/**
 * WordGuesser class
 *
 * <p>Purdue University -- CS18000 -- Spring 2026</p>
 *
 * @author Ryan Lin
 * @version March 28, 2026
 */

public class WordGuesser {
    private String[][] playingField;
    private int round;
    private String solution;

    public WordGuesser(String solution) {
        this.solution = solution;
        this.round = 1;
        this.playingField = new String[5][5];

        //empty space
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                playingField[i][j] = " ";
            }
        }
    }

    //METHODS
    public String[][] getPlayingField() {
        return playingField;
    }
    public int getRound() {
        return round;
    }
    public String getSolution() {
        return solution;
    }
    public void setPlayingField(String[][] playingField) {
        this.playingField = playingField;
    }
    public void setRound(int round) {
        this.round = round;
    }
    public void setSolution(String solution) {
        this.solution = solution;
    }


    public boolean checkGuess(String guess) throws InvalidGuessException {
        if (guess == null || guess.length() != 5) {
            throw new InvalidGuessException("Invalid Guess!");
        }

        int row = this.round - 1;

        for (int i = 0; i < 5; i++) {
            char c = guess.charAt(i);
            if (c == solution.charAt(i)) {
                playingField[row][i] = "'" + c + "'";
            } else if (solution.indexOf(c) != -1) {
                playingField[row][i] = "*" + c + "*";
            } else {
                playingField[row][i] = "{" + c + "}";
            }

        }

        this.round++;

        return guess.equals(solution);

    }
    public void printField() {
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print(playingField[i][j]);
                if (j < 4) {
                    System.out.print(" | ");
                }
            }
            System.out.println();
        }
    }
}
