package newPractice.src;

import  java.util.Scanner;
public class CheckFailorPass {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the marks of student1:");
        int student1 = input.nextInt();
        System.out.print("Enter the marks of student2:");
        int student2= input.nextInt();
        System.out.print("Enter the marks of student3:");
        int student3 = input.nextInt();
        if(student1>33){
            System.out.println("The student1  is passed ");
        }else {
            System.out.println("The student1  is failed ");
        }if(student2>33){
            System.out.println("The student2  is passed ");
        }else {
            System.out.println("The student2  is failed ");
        }if(student3>33){
            System.out.println("The student3 is passed ");
        }else  {
            System.out.println("The student3 is failed ");
        }
    }
}

