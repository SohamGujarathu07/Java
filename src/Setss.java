import java.util.Set;
import java.util.HashSet;
import java.util.TreeSet;
import java.util.Iterator;
// Set member fo collection framework/Api
// 1] Does not give repeated values (COLLECTION OF UNIQUE VALUES)
// 2] Does not give sorted values
// 3] Does not support index values
public class Setss {
    public static void main(String[] args) {
        Set<Integer> nums = new HashSet<>();
//        TreeSet Gives SORTED VALUES
        Set<Integer> nums1 = new TreeSet<>();
        nums1.add(61);
        nums1.add(25);
        nums1.add(48);
        nums1.add(59);
        nums1.add(77);
        nums1.add(6);
        System.out.println(nums1);

        Iterator<Integer> values = nums1.iterator();
        while(values.hasNext()) {
            System.out.println(values.next());
        }

//        for(int n: nums1){
//            System.out.println(n);
//        }

    }
}
