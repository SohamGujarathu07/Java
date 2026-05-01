package Day2;
import java.util.*;
public class Question2_3 {
//    Program 3: Write a Program that accepts an integer from user and prints
//whether that number is odd or even.
//Input: 2
//Output: 2 is an Even Number
    static void even(){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter number:");
        int num = sc.nextInt();
        if(num%2==0){
            System.out.println(num + " is an Even Number");
        }
        else {
            System.out.println(num + "is an Odd Number");
        }
    }

    public static void main(String[] args) {
        even();
    }
}
