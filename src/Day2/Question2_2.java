package Day2;
import java.util.*;
public class Question2_2 {
//    Program 2: Write a Program that accepts an integer from user and print Sum of
//all number up to entered number.
//Input: 10
//Output: The sum number up to 10: 55
    static void sum(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number");
        int sum = 0;
        int n = sc.nextInt();
        for(int i=0;i<=n;i++){
            sum += i;
        }
        System.out.println("The sum number up to "+ n +":"+ sum);
    }
    public static void main(String[] args) {
    sum();
    }
}
