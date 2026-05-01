interface Abc{
    void show();  //method is always public and abstract;
    void Name();
    int age= 19;  // veriable is always Static and final;
    String area= "pune";
}
class Imp implements Abc{
    public void show(){
        System.out.println("In B Show");
    }
    public void Name(){
        System.out.println("My name is soham");
    }
}
public class Inter {
    public static void main(String[] args) {
        Abc obj;
        obj = new Imp();
        obj.show();
        obj.Name();

        System.out.println(Abc.age + " " + Abc.area);
    }
}


