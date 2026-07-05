package newPractice.src;

import java.util.Scanner;
public class checkvalidityoftriangle {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        System.out.print("Enter the sides  p of triangle: ");
        double a = input.nextDouble();
        System.out.print("enter the sides  b of triangle: ");
        double b = input.nextDouble();
        System.out.print("enter the sides h of  triangle: ");
        double c = input.nextDouble();
        if(a+b > c && a+c > b && b+c > a){
            System.out.println("The given triangle is valid");
        }else {
            System.out.println("The given triangle is not valid");
        }
    }
}
