import java.util.*;
public class Factorial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the element:");
        double n = sc.nextDouble();
        double fact = 1;
        for(int i =1;i<=n;i++){
             fact *= i;
        }
        System.out.println(fact);
    }
}
