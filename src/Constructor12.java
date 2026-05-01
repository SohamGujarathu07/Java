    import java.util.Scanner;
    class Rectangle {
        private int length;
        private int breadth;

        // Constructor for square
        public Rectangle(int side) {
            length = side;
            breadth = side;
        }

        // Constructor for rectangle
        public Rectangle(int l, int b) {
            length = l;
            breadth = b;
        }

        // Method to calculate area
        public int getArea() {
            return length * breadth;
        }
    }

    class Constructor12 {
        public static void main(String[]args) {
            Rectangle rect = new Rectangle(4, 5); // Rectangle object
            Rectangle sq = new Rectangle(5);      // Square object
            System.out.println(rect.getArea());   // Output area of rectangle
            System.out.println(sq.getArea());     // Output area of square
        }
    }


