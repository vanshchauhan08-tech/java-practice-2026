package newPractice.src;

import java.util.Scanner;
public class factorial {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = input.nextInt();
        int result = factorial(num);
        System.out.println(result);
    }
    public static int factorial(int num) {
        int i = 1;
        int fact = 1;
        if (num == 0) {
            return 1;
        }else {
            while (i <= num) {
                fact = fact * i;
                i = i + 1;
            }
        }
        return fact;
    }
}
