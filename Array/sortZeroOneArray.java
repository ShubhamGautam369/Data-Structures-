public class sortZeroOneArray {
    public static void main(String[] args) {
        int[] arr = {0,1,1,0,1,0,0,1,1,0};
        int n = arr.length;
        for (int ele : arr) {
            System.out.print(ele+" ");
        }
        System.out.println();
        // first method
        // int noOfZero = 0;
        // for (int i = 0; i <n; i++) {
        //     if(arr[i]==0) noOfZero++;      
        // }
        // for (int i = 0; i <n; i++) {
        //     if(i<noOfZero) arr[i] = 0;
        //     else arr[i] = 1;
        // }
        // for (int i : arr) {
        //     System.out.print(i+" ");
        // }

        // second & perfect method
        int i = 0,j=n-1;
        while (i<j) {
            if(arr[i]==0) i++;
            else if(arr[j]==1) j--;
            // agar if else nahi lena to yahin par if(i>j) break; laga dena hai
            else if(arr[i]==1 && arr[j]==0){
                // like a swap
                arr[i] = 0;
                arr[j] = 1;
            }
            
        }
        for (int ele : arr) {
                System.out.print(ele+" ");
            }
    }
}
