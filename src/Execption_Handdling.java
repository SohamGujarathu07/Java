public class Execption_Handdling { // Match the filename here
    public static void main(String[] args) {
        int i = 15;
        int j = 0;
        int[] num = new int[5];

        try {
            j = 10 / i;
            if(j==0){
                throw new ArithmeticException("Ans cannot Be Zero");
            }
        }
        catch (ArithmeticException e) {
          j = 10/1;
            System.out.println("Default value " + e);
        }
        catch(Exception e){
            System.out.println("error" + e);
        }
        System.out.println(j);
        System.out.println("Soham Gujarathi");
    }
}


