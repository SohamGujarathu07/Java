import java.util.Locale;
import java.util.Scanner;
public class java_strings {
    public static void main(String[] args){
       /* String name = new String("soham");
        System.out.print(name);
        String name1 =" Gujarathi";
        System.out.println(name1);
        int a = 77;
        float b = 22.74f;
        System.out.printf("value of a is %d and value os b is %f ", a, b);

        System.out.println("Enter the Strin:");
        Scanner sc = new Scanner(System.in);
        String string1 = sc.nextLine();
        System.out.println(string1);*/

//        int a= 6;
//        float b = 5.6465f;
//        System.out.printf("a is %d and b is %f", a, b);

        int a = 6;
        float b = 5.6454f;
        System.out.printf("The value of a is %d and value of b is %8.2f \n", a, b);
        String name = "Soham";
        System.out.println(name.substring(1,3));
        System.out.println(name.indexOf("ham"));
        System.out.println(name.toLowerCase());
        String str = "        soham     ";
        System.out.println(str);
        System.out.println(str.trim());
        System.out.println(name.replace('h','a'));


//         Problem 2
        String text = "To My     Friend";
        text = text.replace(" ", "_");
        System.out.println(text);


        String letter = "Dear <|name|>, Thanks a lot!";
        letter = letter.replace("<|name|>", "Sachin");
        System.out.println(letter);

    }
}
