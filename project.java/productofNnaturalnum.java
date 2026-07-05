package newPractice.src;

import java.util.Scanner;
public class productofNnaturalnum {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        System.out.print("enter n:");
        int n = input.nextInt();
        Productof(n);
    }
    public static void Productof(int n){
        int p = 1;
        for(int i=1;i<=n;i++){
            p*=i;
            System.out.println(p);
        }
    }
}

