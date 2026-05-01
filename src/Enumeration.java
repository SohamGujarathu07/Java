enum Status{
    Running,Pending,Failed,Success
}
public class Enumeration {
    public static void main(String[] args) {
        Status s = Status.Failed;
//        System.out.println(s.getClass().getSuperclass()); // pints super  class
        System.out.println(s);
        System.out.println(s.ordinal()); // for getting order (.ordinal is used)
//        to print all values;
//        Status [] s1 = Status.values();
//        for(Status c : s1) {
//            System.out.println(c);
//        }

//        enum with switch
        switch (s){
            case Running:
                System.out.println("All good");
                break;
            case Pending:
                System.out.println("pleas Wait");
                break;
            case Failed:
                System.out.println("Try Again");
                break;
            default:
                System.out.println("done");
                break;
        }

    }

}
