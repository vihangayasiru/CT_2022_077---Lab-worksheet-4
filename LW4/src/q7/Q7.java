package q7;

import java.util.Scanner;

public class Q7 {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int number;
        int count = 0;

        System.out.print("Enter a number: ");
        number = input.nextInt();


        if (number > 0) {

            System.out.println(number);

            while (number != 0) {
                count++;
                number = number / 10;
                System.out.println(number);
            }

            System.out.println("Number of digits: " + count);
        }else{
            System.out.println("Invalid input");
        }

    }
}