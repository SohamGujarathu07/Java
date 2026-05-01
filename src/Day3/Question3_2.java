package Day3;

public class Question3_2 {
//Program 2: Write a Program to print cube of first 20 numbers.
//Output:
//Cube of 1: 1
//Cube of 2: 8
//Cube of 3: 27
// .
// .
// .
// Cube of 20: 8000
    static void cube(){
        for(int i =1;i<=20;i++){
            int cb = (int) Math.pow(i,3);
            System.out.println("cube of "+i+": "+cb);
        }
    }

    public static void main(String[] args) {
        cube();
    }
}
