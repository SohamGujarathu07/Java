class SohamException extends Exception{
    public SohamException(String Str){
        super(Str);
    }
}
public class Coastum_Exception {
    public static void main(String[] args) {
        int i = 15;
        int j = 0;

        try {
            j = 10 / i;
            if(j==0){
                throw new SohamException("Ans cannot Be Zero");
            }
        }
        catch (SohamException e) {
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
