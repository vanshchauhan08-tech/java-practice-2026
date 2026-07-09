package newPractice.src;

import java.util.Scanner;
public class productOfDigit {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a multidigit number: ");
        int num = input.nextInt();
        result(num);
    }
    public static void result(int num){
        int product = 0;
        while(num!=0){
            int digit = num%10;
            product =product * digit;
            num=num/10;
        }System.out.println("The sum of entered number's digit is:"+product);
    }
}
