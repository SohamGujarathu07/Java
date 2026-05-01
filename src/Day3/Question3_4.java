package Day3;
import java.util.*;
public class Question3_4 {
//    Program 4: Write a Program that accepts an integer from user and print table
//of that number.
//Input: 4
//Output: 4 8 12 16 20 24 28 36 40

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number: ");
        int num = sc.nextInt();
        for(int i=1;i<=10;i++){
            int table = num * i;
            System.out.print(table);
            System.out.print(" ");
        }
    }
}
