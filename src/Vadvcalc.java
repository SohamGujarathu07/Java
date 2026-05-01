

//class Calc {
//    public int add(int a,int b){
//        return a+b;
//    }
//
//    public int sub(int a,int b){
//        return a-b;
//    }
//}
class Advcalc  {
    public int mult(int a ,int b){
        return a*b;
    }
    public int div(int a,int b){
        return a/b;
    }
    
}
public class Vadvcalc extends Advcalc {
    // Example of Multi Level inheritance
public double power(int a, int b){
    return Math.pow(a,b);
}    
public static void main(String[] args) {
    // System.out.println("hello");
    Vadvcalc obj = new Vadvcalc();
//    int r1 = obj.add(5, 10);
//    int r2 = obj.sub(10,2);
    int r3 = obj.mult(10,2);
    int r4 = obj.div(10,2);
    double r5 = obj.power(4,2);

//    System.out.println(r1);
//    System.out.println(r2);
    System.out.println(r3);
    System.out.println(r4);
    System.out.println(r5);
    
}
}
