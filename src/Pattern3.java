
import java.util.*;
public class Pattern3 {
    public static void main(String[] args) {
        /*Print following pattern:
        A
        BC
        DEF
        GHIJ
         */ 
        Scanner sc = new Scanner(System.in);

        System.out.print("enter the number:");
        int n = sc.nextInt();
        char ch = 'A';
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(ch);
                ch++;
            }
            System.out.println();
        }
    }
}
