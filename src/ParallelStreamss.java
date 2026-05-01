import java.util.ArrayList;
import java.util.List;
import java.util.Random;
public class ParallelStreamss{
    public static void main(String[] args){
       int size = 10000;
        List<Integer> nums = new ArrayList<>(size);
        Random ran =new Random();
        for(int i=1; i<=size;i++){
            nums.add(ran.nextInt(100));
        }
        System.out.println(nums);

        int sum1 = nums.stream()
                      .map(i->i*2)
                      .reduce(0,(c,e)->c+e);
        int sum2 = nums.stream()
                .map(i->i*2)
                .mapToInt(i->i)
                .sum();

        int sum3 = nums.parallelStream()
                .map(i->i*2)
                .mapToInt(i->i)
                .sum();
    }
}