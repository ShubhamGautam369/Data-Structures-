public class min {
    public static void main(String[] args) {
        int arr[] = {9,4,2,5,15,21,25,84,65,15,11,55};
        int n = arr.length;
        int min = Integer.MAX_VALUE;
        for(int i=0;i<n;i++){
            min = Math.min(min, arr[i]);
        }
         System.out.print(min);   
        
    
    }
}
