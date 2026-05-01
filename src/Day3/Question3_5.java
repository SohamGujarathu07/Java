package Day3;

public class Question3_5 {
//    Program 5: Write a Program to print following Pattern.
//Output:
//0
//0 0
//0 0 0
//0 0 0 0
    public static void main(String[] args) {
        for(int i=1;i<=4;i++){
            for (int j=1;j<=i;j++){
                System.out.print("0 ");

            }
            System.out.println();
        }
    }
}
