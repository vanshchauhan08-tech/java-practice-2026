package newPractice.src;

import java.util.Scanner;
public class printevenuptoN {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the value of n: ");
        int n = input.nextInt();
        int result = Count(n);
        System.out.println(result);
    }


    public static int Count(int n){
        for(int i=0;i<=n;i=i+2) {
            System.out.println(i);
        }
        return n;
    }
}
