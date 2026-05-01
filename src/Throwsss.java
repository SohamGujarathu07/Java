public class Throwsss {
    static void abc() throws Exception{
        int i = 50/0;
        System.out.println(i);
    }
    static void pqr() throws Exception{
        int j = 70/0;
        System.out.println(j);
    }
    static void wxy(){
        System.out.println("java is gr8 language");
        System.out.println("Errors can be handdled using exceptions");
        try{
            abc();
            pqr();
        }
        catch (Exception e){
            System.out.println("Error:" + e);
            e.printStackTrace();
        }
    }
    public static void main(String[] args) {
         wxy();
    }
}
