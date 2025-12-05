import java.util.*;
import java.io.*;

public class WordleGame {

    private String answer;
    private List<String> allowedWords;
    private List<String> solutions;

    public WordleGame(String allowedFile, String solutionsFile) {
        this.allowedWords = loadWords(allowedFile);
        this.solutions = loadWords(solutionsFile);
        pickRandomWord();
    }



    private List<String> loadWords(String fileName) {
        try (InputStream in = getClass().getClassLoader().getResourceAsStream(fileName)) {
        if (in == null) {
            throw new FileNotFoundException("File not found: " + fileName);
        }
        BufferedReader reader = new BufferedReader(new InputStreamReader(in));
        return reader.lines()
                     .map(String::trim)
                     .filter(s -> !s.isEmpty())
                     .toList();
    } catch (IOException e) {
        throw new RuntimeException(e);
    }
    }



    public void pickRandomWord() {
        Random rand = new Random();
        answer = solutions.get(rand.nextInt(solutions.size()));
    }



    public boolean isValidGuess(String guess) {
        guess = guess.toLowerCase();
        return allowedWords.contains(guess) || solutions.contains(guess);
    }



    public String getAnswer() {
        return answer;
    }



    public int[] checkGuess(String guess) {
        guess = guess.toLowerCase();
        answer = answer.toLowerCase();
        int[] result = new int[5];
        boolean[] used = new boolean[5];

        for (int i = 0; i < 5; i++) {
            if (guess.charAt(i) == answer.charAt(i)) {
                result[i] = 2;
                used[i] = true;
            }
        }

        

        for (int i = 0; i < 5; i++) {
            if (result[i] == 0) {
                char c = guess.charAt(i);
                for (int j = 0; j < 5; j++) {
                    if (!used[j] && answer.charAt(j) == c) {
                        result[i] = 1;
                        used[j] = true;
                        break;
                    } // end if

                } // end for

            } // end if

        } // end for

        return result;
    }

    public boolean isCorrect(String guess) {
        return guess.toLowerCase().equals(answer.toLowerCase());
    }

} // end class
