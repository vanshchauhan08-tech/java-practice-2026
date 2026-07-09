package newPractice.src;

import java.util.Scanner;
public class CheckUpperandLowercase {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a alphabet: ");
        char ch = input.next().charAt(0);
        if(ch >= 'a' && ch <= 'z'){
            System.out.println("it is a lower case letter");
        }else if(ch >= 'A' && ch <= 'Z'){
            System.out.println("it is a upper case letter");
        }else if(ch >= '0' && ch <= '9'){
            System.out.println(" it is a digit");
        }else{
            System.out.println("invalid entry");
        }
    }
}
