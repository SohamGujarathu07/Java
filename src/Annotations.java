 class AA {
    public void showsInClassMain(){
        System.out.println("In A Show");
    }
}
class BB extends AA{
    @Override   //Annotation
    public void showsInClassMain(){
        System.out.println("In B Show");
    }
}
public class Annotations{
public static void main(String[] args) {

    BB obj = new BB();
    obj.showsInClassMain();
    }
}