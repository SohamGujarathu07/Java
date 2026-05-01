
public class Pattern {
    public static void main(String[] arg) {
        // Problem no1

        int a = 4;
        for (int i = 0; i <= a; i++) {
            for (int j = i; j > 0; j--) {
                System.out.print("*");
            }
            System.out.print('\n');
        }
        System.out.println();
    }
}
