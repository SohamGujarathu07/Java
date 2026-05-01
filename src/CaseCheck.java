import java.util.*;
public class CaseCheck {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter letter:");
        char ch = sc.next().trim().charAt(0);
        if (ch >= 'a' && ch <= 'z'){
            System.out.println("Lower case");
        }
        else {
            System.out.println("Upper case");
        }
    }
}
