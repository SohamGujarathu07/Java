import java.awt.*;
import  java.util.Collection;
import java.util.ArrayList;
import java.util.List;

public class Collectionss {
//    collection API - Concept
//    API - (Application Programming Interface)
//
//    Collection - Interface  -->> List         Queue     Set
//                                   |            |        |
//                                   ArrayList  DeQueue   HashSet , TreeSet
//                                   LinkedList           Linked HashSet
//    Collections - Class

//    Working with collection (interface)
public static void main(String[] args) {
//    Don't have Indexing for Collection Interface So To work with Indexing we use LISTS
//    By default collection Api works with Objects
//    Collection<Integer> nums = new ArrayList<Integer>();
    List<Integer> nums = new ArrayList<Integer>();
    nums.add(7);
    nums.add(8);
    nums.add(6);
    nums.add(5);
    System.out.println(nums);
    System.out.println(nums.get(2));
    for(int n:nums){
        System.out.println(n);
    }
    }
}
