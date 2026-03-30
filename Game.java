import java.util.Scanner;
import java.util.Random;

public class Game {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int newnum = rand.nextInt(100) + 1; 
        int guess = 0;
        int attempts = 0;

        while (guess != newnum) {

            System.out.print("Enter your guessing number : ");
            guess = sc.nextInt();
            attempts++;

            if (guess > newnum) {
                System.out.println("Too high!");
            } 
            else if (guess < newnum) {
                System.out.println("Too low!");
            } 
            else {
                System.out.println("Correct!");
                System.out.println("Attempts: " + attempts);
            }
        }

        sc.close();
    }
}