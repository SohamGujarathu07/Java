import java.util.Scanner;
public class conditionals {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter ur age:");
        int age = sc.nextInt();
        if(age >= 18){
            System.out.println("Can drive!!");
        }
        else {
            System.out.println("Cannot Drive!!");
        }
    }
}
