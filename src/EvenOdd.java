// public class EvenOdd {

//     public static void main(String[] args) {
//         double a = 2.8;
//         if(a % 2 ==0){
//             System.out.println("Even Number");
//         }
//         else{
//             System.out.println("Odd number");
//         }
//     }
// }
import java.util.Scanner;

public class EvenOdd {

    public static void main(String[] args) {

        Scanner reader = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = reader.nextInt();

        if(num % 2 == 0)
            System.out.println(num + " is even");
        else
            System.out.println(num + " is odd");
    }
}
