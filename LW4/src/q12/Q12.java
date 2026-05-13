package q12;

import java.util.Scanner;

public class Q12 {
    static void main(String[] args) {
        Scanner New_Scanner = new Scanner(System.in);

        System.out.println("Enter the Sentence");
        String sentence = New_Scanner.nextLine();

        System.out.println("Enter the word to replace:");
        String old_word = New_Scanner.nextLine();

        System.out.println("Enter the word to replace:");
        String new_word = New_Scanner.nextLine();

        String updated_sentences= sentence.replaceAll(old_word, new_word);
        System.out.println("Updated sentences: " + updated_sentences);

    }
}
