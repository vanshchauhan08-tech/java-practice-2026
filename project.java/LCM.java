package newPractice.src;

import java.util.Scanner;
public class LCM{
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter 1st number: ");
        int n1 = input.nextInt();
        System.out.print("Enter 2nd number: ");
        int n2 = input.nextInt();
        result(n1,n2);
    }
    public static void result(int n1,int n2) {
        int max = Math.max(n1,n2);
        for(int i=max;i<=n1*n2; i++){
            if(i%n1==0 && i%n2==0){
                System.out.println("LCM("+n1+","+n2+")= "+i);
                break;
            }
        }
    }
}
