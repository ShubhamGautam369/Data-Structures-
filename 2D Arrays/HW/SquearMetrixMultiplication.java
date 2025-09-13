public class SquearMetrixMultiplication {
    public static void print(int [][] arr) {
        int m = arr.length;int n = arr[0].length;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println();
    }
    public static void main(String[] args) {
        int mat1[][] = { {1, 1}, {2, 2}, {3, 3} };
        int mat2[][] =  { {1, 1, 1}, {2, 2, 2} };

        if(mat1[0].length != mat2.length){
            System.out.print("Multiplication is not possible");
        }
        else{
            int [][] mat3 = new int[mat1.length][mat2[0].length];
            for (int i = 0; i < mat1.length; i++) {
                for (int j = 0; j < mat2.length; j++) {
                    for (int k = 0; k < mat2[0].length; k++) {
                        mat3[i][j] += mat1[i][k]*mat2[k][j];
                    }
                }
            }
        print(mat1);
        print(mat2);
        print(mat3);
        }

    }
}
