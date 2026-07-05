package newPractice.src;

import java .util.Scanner;
public class printNaturalnum {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("enter n:");
        int n = input.nextInt();
        number(n);
    }


    public static int number(int n){
        for(int i=1;i<=n;i++){
            System.out.println(i);
        }
        return n;
    }
}
