class S{
    public void show(){
        System.out.println("In S show");
    }
}
public class AnonymusI_nner {
    public static void main(String[] args) {
        S obj = new S(){
            public void show(){
                System.out.println("In new show");
            }
        };
        obj.show();
    }
}
