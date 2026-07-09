package newPractice.src;

import java.util.Scanner;
public class checkingNumber {
    public static void main(String[] args) {
        System.out.println("welcome to checking number");
        System.out.print("Please enter a number:");
        Scanner input = new Scanner(System.in);
        int num = input.nextInt();
        if(num<0){
            System.out.println("number is negative");
        } else if (num==0) {
            System.out.println("number is zero");
        } else if (num%2==0) {
            System.out.println("number is whole,even ana positive");
        }
    }
}
