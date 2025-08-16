import java.util.Scanner;
import java.util.Random;

public class GuessingGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int numberToGuess = rand.nextInt(100) + 1; // Random number between 1–100
        int userGuess = 0;
        int attempts = 0;
        boolean guessed = false;

        System.out.println("Welcome to the Guessing Game!");
        System.out.println("I have chosen a number between 1 and 100.");
        System.out.println("You have only 3 chances to guess it!");

        while (userGuess != numberToGuess && attempts < 3) {
            System.out.print("Enter your guess: ");
            userGuess = sc.nextInt();
            attempts++;

            if (userGuess < numberToGuess) {
                System.out.println("Too low! Try again.");
            } else if (userGuess > numberToGuess) {
                System.out.println("Too high! Try again.");
            } else {
                System.out.println("Congratulations! You guessed the number " 
                                   + numberToGuess + " in " + attempts + " attempts.");
                guessed = true;
            }
        }

        if (!guessed) {
            System.out.println("Oops! You lost. The correct number was " + numberToGuess + ".");
        }

        sc.close();
    }
}
