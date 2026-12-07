import java.util.Scanner;

public class Question27 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int secretNumber = 25;
        int guess;

        do {
            System.out.print("Guess the number: ");
            guess = input.nextInt();

            if (guess > secretNumber) {
                System.out.println("Too high!");
            }
            else if (guess < secretNumber) {
                System.out.println("Too low!");
            }
            else {
                System.out.println("Correct! You guessed it.");
            }

        } while (guess != secretNumber);
        input.close();
    }
}