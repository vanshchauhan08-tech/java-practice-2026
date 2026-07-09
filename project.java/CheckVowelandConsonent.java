package newPractice.src;

import java.util.Scanner;
public class CheckVowelandConsonent {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter your alphabet:");
        char digit = input.next().charAt(0);
        if(digit=='a'||digit=='A'){
            System.out.println("The entered alphabet is Vowel");
        }else if(digit=='e'||digit=='E') {
            System.out.println("The entered alphabet is Vowel");

        }else if(digit=='i'||digit=='I') {
            System.out.println("The entered alphabet is Vowel");

        }else if(digit=='o'||digit=='O') {
            System.out.println("The entered alphabet is Vowel");

        }else if(digit=='u'||digit=='U') {
            System.out.println("The entered alphabet is Vowel");
        }else {
            System.out.println("The entered alphabet is consonant");
        }

    }
}
