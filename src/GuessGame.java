import java.util.Random;

public class GuessGame {
    private static final int secretNumber;

    static {
        Random rand = new Random();
        secretNumber = rand.nextInt(100) + 1;
    }

    public static boolean guessGame(int guess) {
        if (guess < 1 || guess > 100) {
            System.out.println("Write a number between 1 and 100");
            return false;
        } else if (guess < secretNumber) {
            System.out.println("Your number is too low");
            return false;
        } else if (guess > secretNumber) {
            System.out.println("Your number is too high");
            return false;
        } else {
            System.out.println("You guessed the correct number!");
            return true;
        }
    }
}
