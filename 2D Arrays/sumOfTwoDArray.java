public class sumOfTwoDArray {

    public static void main(String[] args) {
        int [][] arr = {{1,2,8,},{15,2,19},{34,-51,22}};
        int sum = 0;

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length; j++) {
                sum += arr[i][j];
            }
        }

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length; j++) {
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
        System.out.print("Sum of all elementint this array : "+sum);
    }
}