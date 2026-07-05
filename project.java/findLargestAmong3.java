package newPractice.src;

import java.util.Scanner;
public class findLargestAmong3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter  number 1:");
        int num1 = input.nextInt();
        System.out.print("Enter  number 1:");
        int num2 = input.nextInt();
        System.out.print("Enter  number 1:");
        int num3 = input.nextInt();
        if(num1>num2 && num2<num3){
            System.out.println("The largest number is "+num1);
        }else if(num1<num2 && num2>num3){
            System.out.println("The largest number is "+num2);
        }else{
            System.out.println("The largest number is "+num3);
        }

    }
}
