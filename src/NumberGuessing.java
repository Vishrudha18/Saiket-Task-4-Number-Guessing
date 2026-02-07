import java.util.Random;
import java.util.Scanner;

public class NumberGuessing {

    public static void main(String[] args) {

        Random random = new Random();
        Scanner sc = new Scanner(System.in);

        int numberToGuess = random.nextInt(100) + 1;
        int guess;
        int attempts = 0;

        System.out.println("🎯 Welcome to the Number Guessing Game!");
        System.out.println("Guess a number between 1 and 100");

        while (true) {
            System.out.print("Enter your guess: ");
            guess = sc.nextInt();
            attempts++;

            if (guess > numberToGuess) {
                System.out.println("Too high! Try again.");
            } 
            else if (guess < numberToGuess) {
                System.out.println("Too low! Try again.");
            } 
            else {
                System.out.println("🎉 Congratulations! You guessed the number correctly.");
                System.out.println("Total attempts: " + attempts);
                break;
            }
        }

        sc.close();
    }
}
