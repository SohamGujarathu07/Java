package Day2;

public class Question2_5 {
//    Program 5: Write a Program to print following Pattern.
//Output:
// 0 0 0 0
//1 1 1 1
//0 0 0 0
//1 1 1 1
static void pattern(){
    for(int i=1;i<=4;i++){
        for (int j=1;j<=4;j++){
            if(i%2==0){
                System.out.print("1");
            }
            else {
                System.out.print("0");
            }
        }
        System.out.println();
    }
}

    public static void main(String[] args) {
        pattern();
    }
}
