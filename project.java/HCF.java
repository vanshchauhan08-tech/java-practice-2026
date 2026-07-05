package newPractice.src;

import java.util.Scanner;
public class HCF{
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter 1st number: ");
        int n1 = input.nextInt();
        System.out.print("Enter 2nd number: ");
        int n2 = input.nextInt();
        result(n1,n2);
    }
    public static void result(int n1,int n2) {
        int min = Math.min(n1,n2);
        for (int i=min;i>=1;i--){
            if(n1%i==0 && n2%i==0){
                System.out.println("hcf of "+n1+" and "+n2+" is ="+i);
                break;
            }
        }
    }
}
