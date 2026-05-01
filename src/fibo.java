import java.util.Scanner;

public class fibo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = 0;
        int b = 1;
       int n = sc.nextByte();
        int count = 2;
//        for(int n = 0;n<7;n++)
        while(count <= n) {
         int temp = b;
            b = a+b;
            a = temp;
            count++;
        }
        System.out.println(b);
    }
}
