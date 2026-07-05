package newPractice.src;

import java.util.Scanner;
public class FindSumOfdigit {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a multidigit number: ");
        int num = input.nextInt();
        result(num);
    }
    public static void result(int num){
        int sum = 0;
        while(num!=0){
            int digit = num%10;
            sum += digit;
            num/=10;
        }System.out.println("The sum of entered number's digit is:"+sum);
    }
}
