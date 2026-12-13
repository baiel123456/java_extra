import java.util.Scanner;
import java.util.Random;

public class fortunewheel {

    // One Scanner for the whole program
    static Scanner sc = new Scanner(System.in);

    static String pickWord(String[] words, Random rnd) {
        return words[rnd.nextInt(words.length)];
    }

    static void printWord(String word, boolean[] revealed) {
        System.out.print("Word: ");
        for (int i = 0; i < word.length(); i++) {
            if (revealed[i]) {
                System.out.print(word.charAt(i) + " ");
            } else {
                System.out.print("_ ");
            }
        }
        System.out.println();
    }

    // Reads one line. Ends the game cleanly if input runs out.
    static String readGuess() {
        if (!sc.hasNextLine()) {
            System.out.println("Input ended. Goodbye.");
            System.exit(0);
        }
        return sc.nextLine().trim();
    }

    static boolean isLetter(char ch) {
        return ch >= 'A' && ch <= 'Z';
    }

    static boolean isWord(String s) {
        for (int i = 0; i < s.length(); i++) {
            if (!isLetter(s.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    // Reveals every position of the letter. Returns how many were newly revealed.
    static int openLetter(String word, boolean[] revealed, char letter) {
        int found = 0;
        for (int i = 0; i < word.length(); i++) {
            if (word.charAt(i) == letter && !revealed[i]) {
                revealed[i] = true;
                found++;
            }
        }
        return found;
    }

    static boolean allRevealed(boolean[] revealed) {
        for (int i = 0; i < revealed.length; i++) {
            if (!revealed[i]) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Random rnd = new Random();
        String[] words = {"JAVA", "SCANNER", "ARRAY", "METHOD", "STRING", "COMPUTER", "PROGRAM"};
        String word = pickWord(words, rnd);
        boolean[] revealed = new boolean[word.length()];
        boolean[] usedLetters = new boolean[26];
        int score = 0;
        int attempts = 6;

        System.out.println("=== WHEEL OF FORTUNE ===");
        System.out.println("Guess one uppercase letter A-Z, or the whole word.");

        while (attempts > 0 && !allRevealed(revealed)) {
            printWord(word, revealed);
            System.out.println("Score: " + score + "  Attempts left: " + attempts);

            // keep asking until the guess is valid and new; bad guesses change nothing
            String guess;
            while (true) {
                System.out.println("Guess:");
                guess = readGuess();
                if (guess.length() == 0 || !isWord(guess)) {
                    System.out.println("Invalid Input");
                } else if (guess.length() == 1 && usedLetters[guess.charAt(0) - 'A']) {
                    System.out.println("Already Guessed");
                } else {
                    break;
                }
            }

            if (guess.length() > 1) {
                // full-word guess
                if (guess.equals(word)) {
                    for (int i = 0; i < word.length(); i++) {
                        score += openLetter(word, revealed, word.charAt(i)) * 10;
                    }
                    System.out.println("Correct word!");
                } else {
                    attempts--;
                    System.out.println("Wrong word! Attempts left: " + attempts);
                }
            } else {
                char letter = guess.charAt(0);
                usedLetters[letter - 'A'] = true;
                int found = openLetter(word, revealed, letter);
                if (found > 0) {
                    score += found * 10;
                    System.out.println("Hit! " + letter + " opened " + found + " time(s), +" + (found * 10));
                } else {
                    attempts--;
                    System.out.println("Miss! Attempts left: " + attempts);
                }
            }
            System.out.println();
        }

        // game over
        System.out.println("Game over");
        printWord(word, revealed);
        if (allRevealed(revealed)) {
            System.out.println("You Win!");
        } else {
            System.out.println("You lose");
        }
        System.out.println("The word was: " + word);
        System.out.println("Your score: " + score);
    }
}
