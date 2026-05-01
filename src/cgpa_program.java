import java.util.Scanner;
public class cgpa_program {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Marks is M1:");
        float M1 = sc.nextFloat();
        System.out.println("Marks in bxe:");
        float bxe = sc.nextFloat();
        System.out.println("Marks in phy:");
        float phy = sc.nextFloat();
        float sum = M1 + bxe + phy;
        float Cgpa = (M1 + bxe + phy)/30;
        System.out.println(Cgpa);

    }

}
