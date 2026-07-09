package newPractice.src;

import java.util.Scanner;
public class repeatingNum {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the number of row you want print: ");
        int num = input.nextInt();
        pyramid(num);

    }
    public static void pyramid(int num){
        for(int i=1;i<=num; i++){
            for(int j=1;j<=i;j++){
                System.out.print(i);
            } System.out.println();

        }
    }
}
