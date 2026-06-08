import java.util.Scanner;

public class NumberGuessingGame {
    public static void main(String[] args) {
        int no = (int) (Math.random() * 100);
        System.out.println("Guess a number between 0 and 99: ");
        boolean guessed = false;
        Scanner sc = new Scanner(System.in);
        while (!guessed) {
            int guess = sc.nextInt();
            if (guess != no) {
                if (guess < no) {
                    System.out.println("Too low! Try again.");
                } else {
                    System.out.println("Too high! Try again.");
                }
            } else {
                guessed = true;
                System.out.println("Congratulations! You guessed the number.");
            }

        }
        sc.close();

    }
}
