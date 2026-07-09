package newPractice.src;

import java.util.Scanner;
public class fibonacci{
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter how many terms: ");
        int num = input.nextInt();

        result(num);
    }

    public static void result(int n) {

        int a = 0;
        int b = 1;
        int c;

        for (int i = 1; i <= n; i++) {

            System.out.print(a + " ");

            c = a + b;
            a = b;
            b = c;
        }
    }
}