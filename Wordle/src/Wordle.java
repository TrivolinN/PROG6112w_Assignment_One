import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;
import java.util.Random;

// For this program i decided to make a word guessing game based on the browser game wordle
// I  made the word guessing game spring themed

public class Wordle {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Welcome message similar to question 1 Section A
        System.out.println("-------------------------");
        System.out.println("    Welcome to Wordle         ");
        System.out.println("-------------------------");

        System.out.print("Press 1 to start or 0 to quit: ");
        String choice = scanner.nextLine();

        // Enhanced switch for player choice which i learnt from (Bro Code,2024)
        switch (choice) {
            case "1" -> {  // Start game option
                // Section to explain how wordle works
                System.out.println("\nHow feedback works:");
                System.out.println("Letter = correct letter in correct position");
                System.out.println("x = letter is in the word but in the wrong position");
                System.out.println("- = letter is not in the word\n");

                // I used an arraylist which i learnt from (Bro Code,2024) to store spring themed words
                ArrayList<String> wordBank = new ArrayList<>(Arrays.asList(
                        "BLOOM", "PETAL", "SUNNY", "RENEW", "TREES", "GROWN"
                ));

                // Pick a random word using Random
                Random random = new Random();
                String targetWord = wordBank.get(random.nextInt(wordBank.size()));


                // Inheritance WordleGame extends Game, so it uses the parent class which i learnt from (Bro Code,2024)
                WordleGame game = new WordleGame(targetWord);

                // Clue for the player
                System.out.println("Clue: The words pertain to Spring.\n");

                System.out.println("Guess the 5-letter word! You have 6 attempts.\n");

                // Game loop
                boolean won = false;

                while (game.getAttempts() < WordleGame.MAX_ATTEMPTS && !won) {
                    System.out.print("Enter guess #" + (game.getAttempts() + 1) + ": ");

                    // String methods trim and to upper which i learnt from (Bro Code,2020)
                    String guess = scanner.nextLine().trim().toUpperCase();

                    if (guess.length() != 5) {  // String method to check input size
                        System.out.println("Please enter exactly 5 letters.");
                        continue;
                    }

                    // Call method from WordleGame (uses ArrayList to store guess & generate feedback)
                    won = game.makeGuess(guess);

                    System.out.println(); // blank line
                }

                // End report
                System.out.println("\n  GAME OVER ");

                if (won) {
                    System.out.println("Congratulations! You guessed the word: " + targetWord);
                }
                else {
                    System.out.println("Sorry, you ran out of attempts. The word was: " + targetWord);
                }

                System.out.println("\nYour guesses:");
                game.printGuesses();  // Used ArrayList to retrieve and print all stored guesses
            }

            case "0" -> System.out.println("bye byee");  // Quit option

            default -> System.out.println("Invalid choice "); // Handles unexpected input
        }

        scanner.close();
    }
}


// Base Game class (can be extended for other games)

class Game {
    public void start() {
        System.out.println("Starting game...");
    }
}

class WordleGame extends Game {
    private String targetWord;  // Stores the word to guess
    private ArrayList<String> guesses; // arrayList to store player's guesses

    public static final int MAX_ATTEMPTS = 6;

    // Constructor initializes the target word and ArrayList
    public WordleGame(String targetWord) {
        this.targetWord = targetWord.toUpperCase();
        this.guesses = new ArrayList<>();
    }

    // Returns number of guesses made
    public int getAttempts() {
        return guesses.size();
    }

    // guess to generate feedback
    public boolean makeGuess(String guess) {
        guesses.add(guess); // ArrayList method: add() stores the guess


        StringBuilder feedback = new StringBuilder();

        for (int i = 0; i < 5; i++) {
            char c = guess.charAt(i);

            if (c == targetWord.charAt(i)) {
                feedback.append(c);   // Letter correct and in the right position
            }
            else if (targetWord.indexOf(c) != -1) {  // string method checks if letter is in the word
                feedback.append("x"); // shows x if letter is in the word but in the wrong position
            }
            else {
                feedback.append("-"); // so - if letter is not in the word
            }
        }

        // Print feedback
        System.out.println("Guess:    " + guess);
        System.out.println("Feedback: " + feedback);

        return guess.equals(targetWord); // String method: equals() for exact match
    }

    // report of guesses
    public void printGuesses() {
        for (int i = 0; i < guesses.size(); i++) {
            System.out.println("Guess #" + (i + 1) + ": " + guesses.get(i));
        }
    }
}          // REFERENCE LIST
//Bro Code ,2024. Java ENHANCED SWITCHES are easy.[video online] Available at <https://www.youtube.com/watch?v=6q2JKiynteM&t=4s> [Accessed 1 September 2025].
// Bro Code, 2024. Learn Java ARRAYLISTS in 9 minutes! 📃. [video online] Available at <https://www.youtube.com/watch?v=wsTSREgCE5E> [ Accessed 1 September 2025].
// Bro Code, 2024. Learn INHERITANCE in 9 minutes! 👨‍👧‍👦. [ video online] Available at <https://www.youtube.com/watch?v=GTP5lVEKXaU> [ Accessed 3 September 2025].
// Bro Code, 2020. Java String methods 💬.[ video online] Available at <https://www.youtube.com/watch?v=P9hEmbfdiuc&t=210s> [ Accessed 3 September 2025].