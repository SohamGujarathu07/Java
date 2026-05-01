package Day1;
import java.util.*;
public class Question4 {
//    Program 4: Write a Program to Print following Pattern.
// 5 4 3 2 1
// 4 3 2 1
// 3 2 1
// 2 1
// 1
    static void pattern(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number");
//        int n = 5;
        int n = sc.nextInt();
        for(int i=n;i>=0;i--){
            for(int j=i;j>=1;j--){
                System.out.print(j);
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        pattern();
    }
}
