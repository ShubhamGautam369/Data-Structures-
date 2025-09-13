public class addMetrix {
    public static void main(String[] args) {
        int [][] a = {{1,2,3},{4,5,6},{7,8,9}};
        int [][] b = {{4,5,8},{0,0,8},{1,2,0}};
        int [][] c = new int[a.length][b.length]; 
        int m = a.length, n = b.length;

        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < b.length; j++) {
                c [i][j] = a[i][j]+b[i][j];
            }
        }
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < b.length; j++) {
                System.out.print(c[i][j] + " ");
            } 
               System.out.println();

        }
    }
}
