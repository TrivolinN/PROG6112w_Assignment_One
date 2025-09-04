import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class WordleTest {

    @Test
    void testCorrectGuess() {
        // check if the game detects the correct word
        WordleGame game = new WordleGame("TREES");
        boolean result = game.makeGuess("TREES");
        assertTrue(result); // should return true
    }

    @Test
    void testWrongGuess() {
        // check if the game detects wrong word
        WordleGame game = new WordleGame("TREES");
        boolean result = game.makeGuess("HAPPY");
        assertFalse(result); // should return false not correct
    }

    @Test
    void testFeedbackLetter() {
        // check if feedback works
        WordleGame game = new WordleGame("BLOOM");
        game.makeGuess("TREES"); // guess is 5 letters

        assertEquals(1, game.getAttempts()); // should be 1 attempt
    }


    public static void main(String[] args) {
        WordleTest test = new WordleTest();
        test.testCorrectGuess();
        test.testWrongGuess();
        test.testFeedbackLetter();
        System.out.println("all tests done, check console for any errors");
    }
}
