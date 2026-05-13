package q8;

import java.util.Scanner;

public class Q8 {
    public static void main(String[] args) {
        Scanner newScanner = new Scanner(System.in);
        System.out.println("Enter number");
        int n = newScanner.nextInt();

        for( int i = 1; i <= 10; i++ ){
            System.out.println(n + " x " + i + " = " + (n*i));
        }
    }
}
