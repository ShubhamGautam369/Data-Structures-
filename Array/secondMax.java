 public class secondMax {
    public static void main(String[] args) {

        int []arr = {10,20,30,40,50};
        int n = arr.length;
        int max = Integer.MIN_VALUE;
        int smax = Integer.MIN_VALUE; //smax means second max
        for (int i = 0; i < n; i++) {
            max = Math.max(max, arr[i]);
        }
        for (int i = 0; i < n; i++) {
            // if(arr[i]>smax) smax = arr[i];
           if(arr[i]!= max) smax = Math.max(smax, arr[i]);
        }
        System.out.print("Second maximam element of array is : "+smax);

    }
}
