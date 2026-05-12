import java.util.Scanner;

public class NumberGuessingGame {
    public static void main(String[] args) throws Exception {
        Integer number = (int) Math.floor(Math.random() * 100);
        Integer difficulty = 1;
        Integer chances = 0;

        Scanner reader = new Scanner(System.in);

        System.out.println("""
                Welcome to the Number Guessing Game!
                I'm thinking of a number between 1 and 100.
                You have 5 chances to guess the correct number.

                Please select the difficulty level:
                1. Easy (10 chances)
                2. Medium (5 chances)
                3. Hard (3 chances)
                    """);

        while (chances == 0) {
            System.out.print("Enter your choice: ");
            try {
                difficulty = reader.nextInt();
                if (difficulty == 1) {
                    chances = 10;
                } else if (difficulty == 2) {
                    chances = 5;
                } else if (difficulty == 3) {
                    chances = 3;
                } else {
                    System.out.println("Please enter a level from the option above.");
                }
            } catch (Exception e) {
                System.out.println("Please enter a level from the option above.");
            }
        }

        Integer guess = null;
        for (int i = 0; i < chances; i++) {
            System.out.print("Enter your guess: ");
            try {
                guess = reader.nextInt();
                if (guess < number) {
                    System.err.println("Incorrect! The number is greater than " + guess + ".");
                } else if (guess > number) {
                    System.err.println("Incorrect! The number is less than " + guess + ".");
                } else {
                    System.out.println("Congratulations! You guessed the correct number in " + i + " attempts.");
                    break;
                }
            } catch (Exception e) {
                System.out.println("Please enter a valid number as your guess.");
                break;
            }

        }
        reader.close();
    }
}