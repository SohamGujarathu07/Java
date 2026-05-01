class calccc{
    public final void Show(){    //!!! CAN'T OVERRIDE THIS MOTHOD !!!!
        System.out.println("by Soham");
    }
    public void add(int a , int b){
        System.out.println(a+b);
    }
}
final class advvcalc extends calccc{     // !!!CAN'T EXTEND THIS CLASS!!!
    public void subb(int a , int b){
        System.out.println(a-b);
    }
//    public void Show(){  (This method will throw error since we have used final key word)
//        System.out.println("by yash");
//    }
}
//class vadvcalc extends advvcalc{  (This will throw error since we have used final key word)
//
//}

public class Finalll {
    public static void main(String[] args) {
        final double pi = 3.14;
//        pi = 4.91; (This line will throw error since we have used final key word)

        advvcalc obj1 = new advvcalc();

        obj1.subb(10,3);
        obj1.Show();
        obj1.add(4,5);
    }
}
