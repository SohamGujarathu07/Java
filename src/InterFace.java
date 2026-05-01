import java.util.*;

interface Base {
    public void calculate();
    public void display();
}

class Square implements Base {
    protected float side, area;

    public void read(float x) {
        side = x;
    }

    public void calculate() {
        area = side * side;
    }

    public void display() {
        System.out.println("Area = " + area);
    }
}

class Rectangless implements Base {
    protected float l, b, area;

    public void read(float x, float y) {
        l = x;
        b = y;
    }

    public void calculate() {
        area = l * b;
    }

    public void display() {
        System.out.println("Area = " + area);
    }
}

public class InterFace {
    public static void main(String args[]) {
        float x, y;

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the length and breadth:");
        x = sc.nextFloat();
        y = sc.nextFloat();


        Square s = new Square();
        s.read(x);
        s.calculate();
        System.out.println("Square:");
        s.display();

        Rectangless h = new Rectangless();
        h.read(x, y);
        h.calculate();
        System.out.println("Rectangle:");
        h.display();
    }
}

