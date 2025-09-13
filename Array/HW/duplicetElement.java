import java.util.Arrays;

public class duplicetElement {
    public static void main(String[] args) {
        int [] arr = {9,4,2,5,15,21,25,84,65,15,11,55};
        int n = arr.length;

        int [] brr = Arrays.copyOf(arr, n);
        brr[0] = 32;
        System.out.print(arr[0]);
        // for (int i : brr) {
        //     System.out.print(i+" ");
        // }
    }
}
