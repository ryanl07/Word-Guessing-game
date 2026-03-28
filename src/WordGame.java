import java.util.Scanner;
import java.io.*;

/**
 * WordGame class
 *
 * <p>Purdue University -- CS18000 -- Spring 2026</p>
 *
 * @author Ryan Lin
 * @version March 28, 2026
 */

public class WordGame {

    public static String welcome = "Ready to play?";
    public static String yesNo = "1.Yes\n2.No";
    public static String noPlay = "Maybe next time!";
    public static String currentRoundLabel = "Current Round: ";
    public static String enterGuess = "Please enter a guess!";
    public static String winner = "You got the answer!";
    public static String outOfGuesses = "You ran out of guesses!";
    public static String solutionLabel = "Solution: ";
    public static String incorrect = "That's not it!";
    public static String keepPlaying = "Would you like to make another guess?";
    public static String fileNameInput = "Please enter a filename";

    public static void updateGameLog(String solution, String[] guesses, boolean solved) {
        File file = new File("gamelog.txt");
        StringBuilder oldContent = new StringBuilder();
        int gamesCompleted = 0;

        if (file.exists()) {
            try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                String firstLine = br.readLine();
                if (firstLine != null && firstLine.startsWith("Games Completed: ")) {
                    gamesCompleted = Integer.parseInt(firstLine.substring(17).trim());
                }
                String line;
                while ((line = br.readLine()) != null) {
                    oldContent.append(line).append("\n");
                }
            } catch (IOException | NumberFormatException e) {
                e.printStackTrace();
            }
        }

        try (PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(file)))) {
            pw.println("Games Completed: " + (gamesCompleted + 1));
            
            if (oldContent.length() > 0) {
                pw.print(oldContent.toString());
            }

            pw.println("Game " + (gamesCompleted + 1));
            pw.println("- Solution: " + solution);
            pw.print("- Guesses: ");
            for (int i = 0; i < guesses.length; i++) {
                pw.print(guesses[i]);
                if (i < guesses.length - 1) {
                    pw.print(",");
                }
            }
            pw.println();
            pw.println("- Solved: " + (solved ? "Yes" : "No"));

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println(fileNameInput);
        String fileName = scanner.nextLine();

        WordLibrary wordLibrary = new WordLibrary(fileName);

        while (true) {
            System.out.println(welcome);
            System.out.println(yesNo);
            String menuChoice = scanner.nextLine().trim();

            if (menuChoice.equals("1")) {
                String solution = wordLibrary.chooseWord();
                WordGuesser guesser = new WordGuesser(solution);
                boolean solved = false;
                String[] allGuesses = new String[5];
                int guessCount = 0;

                while (guesser.getRound() <= 5 && !solved) {
                    System.out.println(currentRoundLabel + guesser.getRound());
                    guesser.printField();
                    System.out.println(enterGuess);
                    String guess = scanner.nextLine();

                    try {
                        solved = guesser.checkGuess(guess);
                        allGuesses[guessCount] = guess;
                        guessCount++;

                        if (solved) {
                            System.out.println(winner);
                            guesser.printField();
                        } else {
                            if (guesser.getRound() <= 5) {
                                System.out.println(incorrect);
                                System.out.println(keepPlaying);
                                System.out.println(yesNo);
                                if (scanner.nextLine().trim().equals("2")) {
                                    break; // User quit mid-game
                                }
                            } else {
                                System.out.println(outOfGuesses);
                                System.out.println(solutionLabel + guesser.getSolution());
                                guesser.printField();
                            }
                        }
                    } catch (InvalidGuessException e) {
                        System.out.println(e.getMessage());
                    }
                }
                //update game log
                String[] finalGuesses = new String[guessCount];
                System.arraycopy(allGuesses, 0, finalGuesses, 0, guessCount);
                updateGameLog(solution, finalGuesses, solved);

            } else if (menuChoice.equals("2")) {
                System.out.println(noPlay);
                break;
            }
        }
    }
}
