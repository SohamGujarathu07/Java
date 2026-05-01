package Day1;
import java.util.*;
public class Question2 {
//    Program 2: Write a Program to display a number in reverse order.
//Input: 123456
//Output: 654321
    static void reverse(){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number to be reversed:");
        int n = sc.nextInt();
        int rev = 0;
        while (n>0) {
            int lastDigit = n % 10;
            rev = (rev*10) + lastDigit;
            n = n / 10;
        }
        System.out.println(rev);

    }
    public static void main(String[] args) {
        reverse();
    }

}