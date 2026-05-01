import java.util.Scanner;
 public class Frequency {
     public static void main(String[] args) {
 //         For a certain electrical circuit with an inductance L and resistance R,
 // the damped natural frequency is given by
 // Frequency = ((1/L*C) - (R^2/4*C^2))^1/2
 // Write a Java program which will accept L, C and R values from the user and will display the frequency.
Scanner scanner = new Scanner(System.in);
System.out.print("Enter the value of Inductance (L): ");
 double l = 10;
System.out.print("Enter the value of Capacitance (C): ");
 double c = 5;
System.out.print("Enter the value of Resistance (R): ");
 double r = 10;
  double ans = (1/l*c)-(r*r/4*c*c);
 double freq = Math.sqrt(ans);
 System.out.println(freq);
     }
 }
//import java.util.Scanner;
//
//public class Frequency {
//    public static void main(String [] args) {
//        // Create a Scanner object for user input
//        Scanner scanner = new Scanner(System.in);
//
//        // Get inductance (L), capacitance (C), and resistance (R) from the user
//        System.out.print("Enter the value of Inductance (L): ");
//        double L = scanner.nextDouble();
//
//        System.out.print("Enter the value of Capacitance (C): ");
//        double C = scanner.nextDouble();
//
//        System.out.print("Enter the value of Resistance (R): ");
//        double R = scanner.nextDouble();
//
//        // Calculate the damped natural frequency
//        double frequency = ((1 / (L * C)) - (R*R/ (4 * C*C)));
//        double ans = Math.sqrt(frequency);
//
//        // Display the frequency
//        System.out.println("The damped natural frequency is: " + ans);
//
//    }
//}
