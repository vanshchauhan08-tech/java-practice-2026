package newPractice.src;

import java.util.Scanner;
public class shadowTrianglePattern {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the number of stars you want print: ");
        int num = input.nextInt();
        Star(num);

    }
    public static void Star(int num){
        for(int i=1;i<=num; i++){
            for(int j=1;j<=i;j++){
                System.out.print("*");
            } System.out.println();

        }for (int i=(num-1);i>=1;i--){
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
