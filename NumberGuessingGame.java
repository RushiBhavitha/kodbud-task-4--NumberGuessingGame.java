import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int randomNumber = rand.nextInt(100) + 1;
        int userGuess;
        int attempts = 0;

        System.out.println("===== NUMBER GUESSING GAME =====");
        System.out.println("Guess a number between 1 and 100");

        do {

            System.out.print("Enter your guess: ");
            userGuess = sc.nextInt();

            attempts++;

            if (userGuess > randomNumber) {
                System.out.println("Too High!");
            } else if (userGuess < randomNumber) {
                System.out.println("Too Low!");
            } else {
                System.out.println("Correct! 🎉");
                System.out.println("You guessed the number in " + attempts + " attempts.");
            }

        } while (userGuess != randomNumber);

        sc.close();
    }
}