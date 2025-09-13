public class rowNumberMaximumSum {
    public static void main(String[] args) {
        int [][] arr = {{1,2,3},{4,5,6},{7,8,9}};
        int sum = 0;
        int temp = 0;
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
           for (int j = 0; j < arr[0].length; j++) {
               sum += arr[i][j];
               temp = sum;
               sum = 0;
           }
               System.out.print(temp + " ");

        }
        System.out.println();
        for (int i = 0; i < arr.length; i++) {
           for (int j = 0; j < arr[0].length; j++) {
               sum += arr[i][j];
               System.out.print(sum + " ");   
           }
        }
        System.out.println();
        for (int i = 0; i < arr.length; i++) {
           for (int j = 0; j < arr[0].length; j++) {
               sum += arr[i][j];
               System.out.print(sum + " ");   
           }
        }
        System.out.println();
        max = Math.max(max, sum);
        System.out.print("Largest row number sum is : "+sum);

    }
    
}
