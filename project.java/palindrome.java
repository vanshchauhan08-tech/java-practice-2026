package newPractice.src;

import java.util.Scanner;
public class palindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string of number: ");
        int num = sc.nextInt();
        palindromes(num);
    }
    public static void palindromes(int num){
        int reversed = 0;
        int originalnum = num;
        while(num!=0){
            int digit = num%10;
            reversed = reversed*10+digit;
            num = num/10;
            System.out.println(reversed);
        }

            if (reversed==originalnum){
                System.out.println("The entered number is a palindrome");
            }else{
                System.out.println("The entered number is not a palindrome");
            }
    }
}
