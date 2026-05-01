import java.util.Scanner;
public class percentage_project{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Marks in English");
        double English = sc.nextInt();
        System.out.println("Marks in Hindi");
        double Hindi = sc.nextInt();
        System.out.println("Marks in Marathi");
        double Marathi = sc.nextInt();
        System.out.println("Marks in Maths");
        double Maths = sc.nextInt();
        System.out.println("Marks in Science");
        double Science = sc.nextInt();

        double sum = English + Marathi + Hindi + Maths + Science;
        System.out.println(sum);
        double percentage = sum/5;
        System.out.println("Percentage is:");
        System.out.println(percentage);

    }

}
