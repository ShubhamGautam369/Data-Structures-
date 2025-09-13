public class largestElement {
    public static void main(String[] args) {
        int [][] arr = {{1,2,-3,4},{0,0,-4,2},{1,-1,2,3},{-4,-5,-7,0}};
        int m = arr.length,n = arr[0].length;
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                max = Math.max(max, arr[i][j]);
            }
        }
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(arr[i][j]+" ");
            }System.out.println();
        }System.out.println();
        System.out.print("Largest eliment of this array is : " + max); 

    }
}
