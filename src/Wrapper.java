public class Wrapper {
    public static void main(String[] args) {
        int num =7;
        // Integer num1 = new Integer(num);   [boxing]
        Integer num1 = num;  // [Auto boxing]
        System.out.println(num1);

        // int num2 = num1.intValue();  // [unboxing]
        int num2 = num1;  // [Auto unboxing]
        System.out.println(num2);

    }
}
