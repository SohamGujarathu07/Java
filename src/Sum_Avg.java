import java.util.*;
public class Sum_Avg {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("How many number do you want to print");
        int n = sc.nextInt();
        double sum =0;
        for (int i = 0;i<n;i++){
            System.out.println("Enter the number");
            double num = sc.nextDouble();
            sum += num;
        }
        double avg = sum/n;
        System.out.println("sum is: "+sum);
        System.out.println("avrage of "+n+" number is: " + avg);
    }
}
