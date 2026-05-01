class Aa{
    int age;
    public void show(){
        System.out.println("In Show");
    }
   static class B{
        public void view(){
            System.out.println("In view");
        }
    }
}
public class Inner {
    public static void main(String[] args) {
        Aa obj = new Aa();
        obj.show();

//        To creat object of class B;
//        Aa.B obj1 =  obj.new B();
//        obj1.view();
//        Used when inner class is static
        Aa.B obj2 = new Aa.B();
    }
}
