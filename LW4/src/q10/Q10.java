package q10;

import org.w3c.dom.xpath.XPathResult;

import java.util.Scanner;

public class Q10 {
    static void main(String[] args) {
        Scanner newScanner = new Scanner(System.in);

        System.out.println("Enter palindrome");
        String palindrome = newScanner.next();

        int left = 0;
        int right = palindrome.length() - 1;
        boolean isPalindrome = true;

        while (left < right) {
            if(palindrome.charAt(left) != palindrome.charAt(right)){
                isPalindrome = false;
                break;
            }
            left++;
            right--;
        }

        if (isPalindrome) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not Palindrome");
        }

    }
}
