 // import java.util.Scanner;

public class maxValue {
    public static void main(String[] args) {
        // Scanner sc = new Scanner(System.in);
        // System.out.print("Enter a  size of array : ");
        // int n = sc.nextInt();
        // int [] arr = new int[n];
        // System.out.print("Enter array element : ");
        // for(int i = 0; i < n; i++){
        //     arr[i] = sc.nextInt();
        // }

        // //solution
        // int max = arr[0];

        // for (int i = 0; i < n; i++) {
        //     if(arr[i]>max)
        //         max = arr[i];
        // }
        // System.out.print("Maximam element of array is : "+max);

 // second & perfect method

        int []arr = {10,20,30,40,50};
        int n = arr.length;
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            // if(arr[i]>max) max = arr[i];
            max = Math.max(max, arr[i]);
        }
        System.out.print("Maximam element of array is : "+max);

    }
}
