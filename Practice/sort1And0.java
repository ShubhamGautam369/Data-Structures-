package Practice;
public class sort1And0 {
    public static void main(String[] args) {
        int[] arr = {1,0,1,0,0,0,1,0,1,1,0};
        int n = arr.length;
        int noOfZero = 0;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i] == 0) noOfZero ++;
        }
        for (int i = 0; i < n; i++) {
            if(i<noOfZero) arr[i] = 0;
            else arr[i] = 1;
        }
        
        for (int i : arr) {
            System.out.print(i+" ");
        }
    }
}
