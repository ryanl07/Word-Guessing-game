import java.util.Random;
import java.io.*;
/**
 * WordLibrary class
 *
 * Contains the library of words used in the puzzle.
 *
 * <p>Purdue University -- CS18000 -- Spring 2026</p>
 *
 * @author Ryan Lin
 * @version March 28, 2026
 */

public class WordLibrary {

    //individual words for library
    private String[] library;
    private int seed;
    private Random random;
    private String fileName;

    /*
    * Read input file to set values for the library and seed
    *
    * Instantiate random field using seed value
    *
    * Call processLibrary method to review words in library
    *
    * */
    public WordLibrary(String fileName) {
        String seedString = "";
        String line;
        this.fileName = fileName;

        int counter = 0;
        try (FileReader fr = new FileReader(fileName)) {
            BufferedReader br = new BufferedReader(fr);
            seedString = br.readLine();

            while ((line = br.readLine()) != null) {
                counter++;
            }
            seed = Integer.parseInt(seedString.substring(6));

            this.random = new Random(seed);

        } catch (Exception e) {
            e.printStackTrace();
        }

        this.library = new String[counter];

        counter = 0;
        try (FileReader fr = new FileReader(fileName)) {
            BufferedReader br = new BufferedReader(fr);
            br.readLine();
            while ((line = br.readLine()) != null) {
                library[counter] = line;
                counter++;
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        try {
            processLibrary();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
    
    public void verifyWord(String word) throws InvalidWordException {
        if (word == null || word.length() != 5) {
            throw new InvalidWordException("Invalid word!");
        }
        for (int i = 0; i < word.length(); i++) {
            if (!Character.isLetter(word.charAt(i))) {
                throw new InvalidWordException("Invalid word!");
            }
        }
    }
    
    public void processLibrary() {
        String[] temp = new String[this.library.length];
        int counter = 0;

        for (String word : library) {
            try {
                verifyWord(word);
                temp[counter] = word;
                counter++;
            } catch (InvalidWordException e) {
                System.out.println(e.getMessage());
            }
        }

        String[] updatedLibrary = new String[counter];
        for (int i = 0; i < counter; i++) {
            updatedLibrary[i] = temp[i];
        }

        this.library = updatedLibrary;
    }

    public String chooseWord() {
        return library[random.nextInt(library.length)];
    }

    public String[] getLibrary() {
        return library;
    }

    public void setLibrary(String[] library) {
        this.library = library;
    }

    public int getSeed() {
        return seed;
    }

    public void setSeed(int seed) {
        this.seed = seed;
    }
}
