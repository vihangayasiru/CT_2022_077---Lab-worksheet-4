package q5;

import java.util.Scanner;

public class Q5 {

    public static void main(String[] args) {

        Scanner newScan = new Scanner(System.in);

        double entree_Price = 0;
        double side_Dish_Price = 0;
        double drink_Price = 0;

        String entree = "";
        String side_Dish = "";
        String drink = "";

        System.out.println("-- ENTREE MENU --");
        System.out.println("1. Tofu Burger - $3.49");
        System.out.println("2. Cajun Chicken - $4.59");
        System.out.println("3. Buffalo Wings - $3.99");
        System.out.println("4. Rainbow Fillet - $2.99");

        System.out.print("Select an entree: ");
        int entreeNo = newScan.nextInt();

        while (entreeNo < 1 || entreeNo > 4) {
            System.out.print("Invalid choice. Enter again: ");
            entreeNo = newScan.nextInt();
        }

        switch (entreeNo) {

            case 1:
                entree_Price = 3.49;
                entree = "Tofu Burger";
                break;

            case 2:
                entree_Price = 4.59;
                entree = "Cajun Chicken";
                break;

            case 3:
                entree_Price = 3.99;
                entree = "Buffalo Wings";
                break;

            case 4:
                entree_Price = 2.99;
                entree = "Rainbow Fillet";
                break;
        }

        System.out.println("\n-- SIDE DISH MENU --");
        System.out.println("1. Rice Cracker - $0.79");
        System.out.println("2. No-Salt Fries - $0.69");
        System.out.println("3. Zucchini - $1.09");
        System.out.println("4. Brown Rice - $0.59");

        System.out.print("Select a side dish: ");
        int sideDishNo = newScan.nextInt();

        while (sideDishNo < 1 || sideDishNo > 4) {
            System.out.print("Invalid choice. Enter again: ");
            sideDishNo = newScan.nextInt();
        }

        switch (sideDishNo) {

            case 1:
                side_Dish_Price = 0.79;
                side_Dish = "Rice Cracker";
                break;

            case 2:
                side_Dish_Price = 0.69;
                side_Dish = "No-Salt Fries";
                break;

            case 3:
                side_Dish_Price = 1.09;
                side_Dish = "Zucchini";
                break;

            case 4:
                side_Dish_Price = 0.59;
                side_Dish = "Brown Rice";
                break;
        }

        System.out.println("\n-- DRINK MENU --");
        System.out.println("1. Cafe Mocha - $1.99");
        System.out.println("2. Cafe Latte - $1.90");
        System.out.println("3. Espresso - $2.49");
        System.out.println("4. Oolong Tea - $0.99");

        System.out.print("Select a drink: ");
        int drinkNo = newScan.nextInt();

        while (drinkNo < 1 || drinkNo > 4) {
            System.out.print("Invalid choice. Enter again: ");
            drinkNo = newScan.nextInt();
        }

        switch (drinkNo) {

            case 1:
                drink_Price = 1.99;
                drink = "Cafe Mocha";
                break;

            case 2:
                drink_Price = 1.90;
                drink = "Cafe Latte";
                break;

            case 3:
                drink_Price = 2.49;
                drink = "Espresso";
                break;

            case 4:
                drink_Price = 0.99;
                drink = "Oolong Tea";
                break;
        }

        double total_Price = entree_Price + side_Dish_Price + drink_Price;

        System.out.println("\n===== ORDER SUMMARY =====");

        System.out.println("Entree     : " + entree);
        System.out.println("Side Dish  : " + side_Dish);
        System.out.println("Drink      : " + drink);

        System.out.printf("Total Price: $%.2f", total_Price);
    }
}