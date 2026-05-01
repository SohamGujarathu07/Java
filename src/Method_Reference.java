import java.util.Arrays;
import java.util.List;
public class Method_Reference {
    public static void main(String[] args) {
        List<String> name = Arrays.asList("Soham","Vivek", "Sagar","Aditya");
        List<String> use = name.stream()
                .map(String :: toUpperCase)
                .toList();

        use.forEach(System.out :: println);
    }
}
