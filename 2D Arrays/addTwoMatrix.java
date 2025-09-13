public class addTwoMatrix {

    public static void main(String[] args) {
        int [][] arr = {{1,2,8},{15,2,19},{34,-51,22}}; 
        int [][] brr = {{2,4,16},{30,4,38},{68,-102,44}};
        int m = arr.length;
        int n = brr.length;
        int [][] crr = new int[m][n];

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length; j++) {
                crr[i][j] = arr[i][j] + brr[i][j];
            }
        }   
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length; j++) {
                System.out.print(crr[i][j] +" ");
            }
            System.out.println();
        }
    }
}