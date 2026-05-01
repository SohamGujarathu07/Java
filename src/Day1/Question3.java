package Day1;
import java.util.*;
public class Question3 {
//    Program 3: Write a Program to that accepts a number from user print
//multiplication of all Even Digits from that number.
//Input: 1234
//Output: The Multiplication of all Even Digits is 8
    static void multiply(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number");
        int n = sc.nextInt();
        int num = 1;
        while(n>0){
            int ld = n % 10;
            if(ld % 2 == 0){
                num *= ld;
            }
            n=n/10;
        }
        System.out.println(num);

    }

    public static void main(String[] args) {
        multiply();
    }
}
