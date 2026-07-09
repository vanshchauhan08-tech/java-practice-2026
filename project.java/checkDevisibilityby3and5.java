package newPractice.src;

import java.util.Scanner;
public class checkDevisibilityby3and5 {
    public static void main(String[] args){
        Scanner input = new Scanner (System.in);
        System.out.print("enter any number:");
        int num = input.nextInt();
        if(num%3==0 && num%5 ==0){
            System.out.println("it is divisible by 3 and 5");
        }else if(num%3 ==0 ){
            System.out.println("it is divisible by 3 ");
        }else if(num%5 ==0){
            System.out.println("it is divisible by 5");
        }else{
            System.out.println("it is neither divisible by 3 nor 5");
        }
    }
}
