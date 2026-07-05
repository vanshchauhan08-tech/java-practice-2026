package newPractice.src;

import java.util.Scanner;
public class findingLargest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter  number 1:");
        int num1 = input.nextInt();
        System.out.print("Enter number 2:");
        int num2 = input.nextInt();
        if (num1 > num2) {
            System.out.println("number 1 is greater than number 2!");
        } else System.out.println("number 2 is greater than number 1!");
    }
}
