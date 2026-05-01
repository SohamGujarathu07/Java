package Day3;

public class Question3_1 {
//    Program 1: Write a program to print squares of first 10 numbers.
//Output:
//Square of 1: 1
//Square of 2: 4
//Square of 3: 9
//.
//.
//.
//Square of 10: 100
    static void square(){
        for(int i=1;i<=10;i++){
            int sqr = (int) Math.pow(i,2);
            System.out.println("Square of "+i+": "+sqr);
        }
    }

    public static void main(String[] args) {
        square();
    }
}
