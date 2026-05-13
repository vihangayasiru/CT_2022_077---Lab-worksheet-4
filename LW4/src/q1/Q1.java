package q1;

import java.util.Scanner;

public class Q1 {
    public static void main(String[] args) {
        Scanner newScan = new Scanner(System.in);

        System.out.println("Enter 1st number");
        int Num1 = newScan.nextInt();
        System.out.println("Enter 2nd number");
        int Num2 = newScan.nextInt();
        System.out.println("Enter 3rd number");
        int Num3 = newScan.nextInt();

        if(Num1 < Num2){
            if(Num1 < Num3){
                System.out.println(Num1 + " is a smallest value");
            }else {
                System.out.println(Num3 + " is a smallest value");
            }
        }else {
            if(Num2 < Num3){
                System.out.println(Num2 + " is a smallest value");
            }else {
                System.out.println(Num3 + " is a smallest value");
            }
        }
    }
}
