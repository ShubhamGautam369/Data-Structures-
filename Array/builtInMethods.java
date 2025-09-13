 import java.util.Arrays;

public class builtInMethods {
    public static void main(String[] args) {
        int [] arr = {50,28,30,10,34};
        // normal loop
        // for (int i = 0; i < arr.length; i++) {
        //     System.out.print(arr[i]+" ");
        // }

       // // for each loop
        for (int ele : arr) {
            System.out.print(ele+" ");
        }
        Arrays.sort(arr);
        System.out.println();

       // // normal loop
        // for (int i = 0; i < arr.length; i++) {
        //     System.out.print(arr[i]+" ");
        // }
        // for each loop
        for (int ele : arr) {
            System.out.print(ele+" ");
        }
    }
}
