package Day2;
import java.util.*;
public class Question2_4 {
//    Program 4: Write a Program to accept 10 integers from user and prints the
//sum & average of entered numbers.
//Input: 1 2 3 4 5 6 7 8 9 10
//   Output:
//Sum of 10 entered Number is: 55
//Average of 10 entered number is: 5.55
    static void sum_avg(){
        Scanner sc = new Scanner(System.in);
        double sum =0;
        int num;
        int totalnum = 10;
        for(int i=1;i<=totalnum;i++){
            System.out.println("Enter number "+i+": ");
            num = sc.nextInt();
            sum += num;
        }
        double avg = sum/totalnum;
        System.out.println("Sum of 10 entered Number is: " + sum);
        System.out.println("Average of 10 entered number is: " + avg);
    }

    public static void main(String[] args) {
        sum_avg();
    }
}
