package newPractice.src;

import java.util.Scanner;
public class printPrimenum {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter num : ");
        int n = input.nextInt();
        Prime(n);
    }



    public static void Prime(int n) {
        for (int num = 2; num <= n; num++) {
            boolean isprime = true;
            for (int i = 2; i < num; i++) {
                if (num % i == 0) {
                    isprime = false;
                    break;
                }
            }
            if (isprime) {
                System.out.print(num + " ");
            }
        }
    }
}
