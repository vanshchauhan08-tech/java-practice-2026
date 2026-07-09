package newPractice.src;

import java.util.Scanner;
public class Armstrong {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a multidigit number: ");
        int num = input.nextInt();
        result(num);
    }
    public static void result(int num){
        int Sum = 0;
        int original = num;
        while(num!=0){
            int digit = num%10 ;
            int cube = digit * digit * digit;
            Sum =Sum + cube;
            num=num/10;
        } System.out.println(Sum);
        if(Sum==original){
            System.out.println("The number "+original+" is an Armstrong number");
        }else{
            System.out.println("The number "+original+" is not an Armstrong number");
        }
    }
}
