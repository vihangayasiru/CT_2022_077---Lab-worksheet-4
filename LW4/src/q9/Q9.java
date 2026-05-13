package q9;

import java.util.Scanner;

public class Q9 {
    static void main(String[] args) {
        Scanner newScanner = new Scanner(System.in);

        System.out.println("Enter a symbol: ");
        String symbol = newScanner.nextLine();

        System.out.println("Enter a row may rows in there : ");
        int row = newScanner.nextInt();

        for (int i = 1; i <= row; i++) {

            for (int j = 1; j <= row-i; j++) {
                System.out.print(" ");
            }
            for (int k = 1; k <= (2 * i - 1); k++) {
                System.out.print(symbol);
            }
            System.out.println();
        }
    }
}
