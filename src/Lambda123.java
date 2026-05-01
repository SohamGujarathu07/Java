@FunctionalInterface
interface Aaa{
    void Show(int i);
}
interface Bb{
    int add(int i,int j);
}
public class Lambda123 {
    public static void main(String[] args) {
        Aaa obj = i ->
       {
            System.out.println("Show:" + i);
        };
        obj.Show(7);

        Bb obj1 = (i,j) -> i+j;
        obj1.add(7,7);
    }
}
// -> is lambda syntax it replaces
//  'new A(){ public void Show'}; part from
//   A obj = new A()
//    {
//    public void Show() {
//     System.out.println("Show Details");
//    }
//  };