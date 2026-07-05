package newPractice.src;

import java.util.Scanner;
public class CountingNtoOne {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("enter the value of n:");
        int n = input.nextInt();
        for(int i = 0; i<=n; i++) {
            System.out.println(n-i);
        }
    }
}
