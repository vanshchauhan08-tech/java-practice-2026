package newPractice.src;

import java.util.Scanner;
public class countDigitinNum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter any  number: ");
        int num = sc.nextInt();
        Counting(num);

    }
    public static void Counting(int num){
        int count = 0;
        while(num!=0){
            num = num/10;
            count++;
            System.out.println(count);
        }
    }
}
