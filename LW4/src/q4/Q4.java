package q4;

import java.util.Scanner;

public class Q4 {
    static void main(String[] args) {
        Scanner newScanner = new Scanner(System.in);

        System.out.println("Enter the Year :");
        int year = newScanner.nextInt();

        if(year % 4 == 0 && year % 100 == 0){
            System.out.println("Year is a leap year");
        }else{
            System.out.println("Year is not a leap year");
        }
    }
}
