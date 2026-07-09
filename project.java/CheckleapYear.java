package newPractice.src;

import java.util.Scanner;
public class CheckleapYear {
    public static void main(String[] args) {
        System.out.println("Welcome to program which will check leap year");
        Scanner input = new Scanner(System.in);
        System.out.print("Enter your year:");
        int year = input.nextInt();
        if(year%4==0 && year%100!=0 || year%400==0){
            System.out.println("The year is leap year: "+year);
        }else {
            System.out.println("The year is not a leap year: "+year);
        }
    }
}
