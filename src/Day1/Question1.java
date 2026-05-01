package Day1;
import java.util.*;
public class Question1 {
//    Program 1: Write a Program to print sum of following series. Take the limiting
//factor from user and print sum up to that element.
//Series: 1, 11, 111, 1111, 11111, 111111, 111111 . . .
//Input: 5
//Output: The Sum is: 12345

 static void Series(){
    Scanner sc = new Scanner(System.in);
     System.out.println("Enter a lmiting Factor to Series");
    int n = sc.nextInt();
    int ser = 0;
    int sum = 0;
    for(int i=0;i<n;i++){
        ser = ser * 10 +1;
        sum += ser;
        System.out.println(sum);
    }

}

    public static void main(String[] args) {
        Series();
    }

}
