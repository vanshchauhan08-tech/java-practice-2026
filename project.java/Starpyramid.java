package newPractice.src;

import java.util.Scanner;

public class Starpyramid {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = input.nextInt();

        pyramid(num);
    }

    public static void pyramid(int num) {

        for (int a = 1; a <= num; a++) {

            // Spaces print
            for (int b = 1; b <= num - a; b++) {
                System.out.print(" ");
            }

            // Stars print
            for (int c = 1; c <= (2 * a - 1); c++) {
                System.out.print("*");
            }

            System.out.println();
        }
    }
}