import java.io.*;
import java.util.*;
 class Rect {
     double area;
     String colour;
   Scanner sc = new Scanner(System.in);
     public Rect(){
         System.out.println("Enter length");
         double length = sc.nextDouble();
         System.out.println("Enter Width");
         double width = sc.nextDouble();
         System.out.println("Enter Colour");
          colour = sc.next();
          area= length*width;
         System.out.println("Area of rectangle: " + area);
   }
}
public class Rectangles {
    public static void main(String[] args) {
        System.out.println("First Rectangle: ");
        Rect r1 = new Rect();
        System.out.println("Second Rectangle: ");
        Rect r2 = new Rect();
        
        if(r1.area == r2.area && r1.colour.equals(r2.colour)){
            System.out.println("Matching Rectangles");
        }
        else{
            System.out.println("Non Matching Rectangles");
        }
    }
        }