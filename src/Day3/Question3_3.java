package Day3;

public class Question3_3 {
//    Program 3: Write a Program to print table of 2.
//Output: 2 4 6 8 10 12 14 16 18 20
public static void main(String[] args) {
    int num = 2;
    for(int i=1;i<=10;i++){
        int table = num * i;
        System.out.print(table);
        System.out.print(" ");
    }
  }
}
