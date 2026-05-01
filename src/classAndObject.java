
class Calculator {
    public int add (int x,int y) {
        int r = x+y;

        return r;
    }
}
public class classAndObject {
    public static void main(String[] arg){
        Calculator calc = new Calculator();
        int result = calc.add(3,4);
        System.out.println(result);
    }
}
