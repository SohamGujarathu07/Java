package Day1;
import java.util.*;
public class Question5 {
    static boolean isPrime(int dig){
        if(dig<2){
            return false;
        }
        for(int i=2;i<=dig/2;i++){
            if(dig%i==0){
                return false;
            }
        }
        return true;
    }
    static void prime(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number");
        String n = sc.nextLine();

        for(int i =0;i<=n.length();i++){
            char ch = n.charAt(i);
            if (Character.isDigit(ch)) {
                int digit = Character.getNumericValue(ch);


                if (isPrime(digit)) {
                    System.out.print(digit + " ");
                }
            }
        }
    }

    public static void main(String[] args) {
        prime();
    }
}
