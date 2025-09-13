public class transposeMatrix {
    public static void main(String[] args) {
        int [][] arr = {{1,2,8},{15,2,19},{34,-51,22}}; 
        int m = arr.length;
        int n = arr[0].length;  
        System.out.println("Normal metrix :-");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println();
        System.out.println("Transpose metrix :- ");
        // storing
        int [][] transpose = new int[n][m];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                transpose [i][j] = arr[j][i];
                System.out.print(transpose[i][j] + " ");
            }
            System.out.println();
        }

    }
}
