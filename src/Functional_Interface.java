@FunctionalInterface
interface A{
      void Show();
}

public class Functional_Interface {
    public static void main(String[] args) {
        A obj = new A()
        {
            public void Show() {
                System.out.println("Show Details");
            }
        };
        obj.Show();
    }
}