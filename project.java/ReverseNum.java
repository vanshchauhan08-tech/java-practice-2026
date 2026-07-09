package newPractice.src;

import java.util.Scanner;
public class ReverseNum {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = input.nextInt();//n=2435
        revrse(num);

    }



    public static void revrse(int num){
        int rev=0;
        while(num!=0) {
            int digit = num % 10;
           rev = rev * 10 + digit;
           num = num/10;
            System.out.println(rev);


        }
    }
}
