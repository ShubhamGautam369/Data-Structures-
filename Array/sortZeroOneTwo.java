 public class sortZeroOneTwo {
    public static void main(String[] args) {
        int[] arr = {0,1,2,0,1,2,0,1,1,2};
        int n = arr.length;
        for (int ele : arr) {
            System.out.print(ele+" ");
        }
        System.out.println();
    //    // first method
    //     int noOfZero = 0, noOfOne = 0;
    //     for (int i = 0; i <n; i++) {
    //         if(arr[i]==0) noOfZero++; 
    //         if(arr[i]==1) noOfOne++;     
    //     }
    //     for (int i = 0; i <n; i++) {
    //         if(i<noOfZero) arr[i] = 0;
    //         else if(i<noOfZero+noOfOne) arr[i] = 1;
    //         else arr[i] = 2;
    //     }
    //     for (int i : arr) {
    //         System.out.print(i+" ");
    //     }

        // second method : dutch Flag Algorithm

        int mid = 0,hi = n-1,lo = 0;
        while (mid<=hi) {
            if(arr[mid]==0){ // swap arr[mid]&arr[lo]
            int temp = arr[mid];
            arr[mid] = arr[lo];
            arr[lo] = temp;
            mid++;
            lo++;
            }
            else if(arr[mid]==1){
                mid++;
            }
            else { // arr[mid] == 2;
            int temp = arr[mid];
            arr[mid] = arr[hi];
            arr[hi] = temp;
            hi--;
            }
        }

    for (int i : arr) {
        System.out.print(i+" ");
    }
    }
}
