import java.util.*;
public class grater_num {
public static void main(String[] args) {
    Scanner sc =new Scanner(System.in);
    System.out.println("ENTER num a");
    int a = sc.nextInt();
    System.out.println("ENTER num b");
    int c = sc.nextInt();
    System.out.println("ENTER num c");
    int b = sc.nextInt();
    // to print gratest of three numbers
    int max = a;
    if (max < b) {
        max = b;
    }
    if (max<c) {
        max=c;
    }
    System.out.println("The max num is:" + max);

    // METHOD 2
   int Max = Math.max(c, Math.max(a,b));
    System.out.println("The Maximum:" + Max);
}
    
}