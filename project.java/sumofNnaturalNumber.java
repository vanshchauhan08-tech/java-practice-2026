package newPractice.src;

import java.util.Scanner;
public class sumofNnaturalNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        System.out.print("enter n:");
        int n = input.nextInt();
        Sum(n);
    }
    public static void Sum(int n){
        int sum = 0;
        for(int i=1;i<=n;i++){
            sum+=i;
            System.out.println(sum);
        }
    }
}
