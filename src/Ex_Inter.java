interface computer{
    void code();
}
class Laptop implements computer{
    public void code(){
        System.out.println("code,compile,run");
    }
}
class Desktop implements computer{
    public void code(){
        System.out.println("code,compile,run:Faster");
    }
}
class Developer{
public void devapp(computer lap){
    lap.code();
    }
}
public class Ex_Inter {
    public static void main(String[] args) {
        computer lap = new Laptop();
        computer desk = new Desktop();

        Developer soahm = new Developer();
        soahm.devapp(desk);
    }
}
