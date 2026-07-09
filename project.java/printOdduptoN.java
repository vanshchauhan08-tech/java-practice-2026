package newPractice.src;

import java.util.Scanner;
class printOdduptoN {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the value of n: ");
        int n = input.nextInt();
        Count(n);

    }


    public static int Count(int n){
        for(int i=1;i<n;i=i+2) {
            System.out.println(i);
        }
        return n;
    }
}

