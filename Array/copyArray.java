 import java.lang.reflect.Array;
import java.util.Arrays;

public class copyArray {
    public static void main(String[] args) {
        int[] arr = {50,28,30,10,34};
        for (int ele : arr) {
            System.out.print(ele + " ");
        }
        System.out.println();
     // shallow copy
        // int [] nums = arr; 
        // for (int ele : arr) {
        //     System.out.print(ele + " ");
        // }
        // nums[0] = 70 ;
        // System.out.println(arr[0]);

     // deep copy
        int[]brr = Arrays.copyOf(arr, arr.length);
        brr[0] = 70;
        System.out.println(arr[0]);
    }
}
