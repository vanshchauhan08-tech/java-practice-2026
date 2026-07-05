package newPractice.src;

import java.util.Scanner;
public class Table {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the number  you need table: ");
        int N = input.nextInt();
        result(N);
    }

    public static void result(int N) {
        for(int i = 1; i<= 10; i++){
            System.out.println(N+"*"+i+"="+N*i);
        }
    }
}
