public class largestElement {

    public static void main(String[] args) {
        int [][] arr = {{1,2,8,},{15,2,19},{34,-51,22}};
        int max = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length; j++) {
                max = Math.max(max, arr[i][j]);
            }
        }

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length; j++) {
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
        System.out.print("Maximam element in this array : "+max);
    }
}