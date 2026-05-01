import java.util.*;
public class SwapInArray{
    static void swap(int[] arr, int index1 , int index2){
        int temp = arr[index1];
        arr[index1] = arr[index2];
        arr[index2] = temp;

    }
    public static void main(String[] args) {
        int [] arr = {77, 85, 9, 45, 5, 62, 25, 78, 54};
        swap(arr,0,4);
        System.out.println(Arrays.toString(arr));
    }
}