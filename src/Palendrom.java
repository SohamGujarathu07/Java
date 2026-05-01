import java.util.*;
public class Palendrom {
//    static void Toloewrcase(){
//        Scanner sc= new Scanner(System.in);
//        System.out.println("Enter string");
//        String Name = sc.nextLine();
//
//        String Input = Name.toLowerCase();
////        System.out.println(Input);
//        int n = Input.length()/2;
//    for(int i =0; i<n/2;i++){
//        if(Input.charAt(i) != Input.charAt(n-i)){
//            System.out.println("FALSE");
//        }
//        else {
//        System.out.println("True");
//        }
//    }
//        }
public static boolean isPalindrome(String str) {
    int n = str.length();

    // Compare characters from beginning and end
    for (int i = 0; i < n/2; i++)
        if (str.charAt(i) != str.charAt(n-i-1))
            return false;

    return true;
}

    public static void main(String[] args) {
//        Toloewrcase();
        isPalindrome("soham");
    }
        }
