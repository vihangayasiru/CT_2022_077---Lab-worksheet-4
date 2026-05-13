package q11;

import java.util.Scanner;

public class q11 {
    static void main(String[] args) {

        Scanner scanner_New = new Scanner(System.in);
        int number = (int)(Math.random() * 100) +  1;

        System.out.println("Guess the number between 1 and 100");
        int user_num = scanner_New.nextInt();


        while (user_num != number) {

            if (user_num < number) {
                System.out.println("Too low! Try again.");
            }else {
                System.out.println("Too high! Try again.");
            }

            System.out.println("Guess again");
            user_num = scanner_New.nextInt();
        }
        System.out.println("You guessed the correct number " +(number) );
    }
}
