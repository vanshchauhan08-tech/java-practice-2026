package newPractice.src;

import java .util.Scanner;
public class Checkprimeornot {
    public static void main(String[] args){
            Scanner input = new Scanner (System.in);
            System.out.print("Enter a number:");
            int num = input.nextInt();
            check(num);

    }



    public static void check(int num){
        if (num <= 1) {
            System.out.println("Not Prime");
            return;
        }
        boolean isPrime = true;
        for (int i = 2; i < num; i++) {
            if (num % i == 0) {
                isPrime = false;
                break;
            }
            }if (isPrime){
                System.out.println(" Prime");
            }else  {
                System.out.println(" Not Prime");
            }
        }
    }
