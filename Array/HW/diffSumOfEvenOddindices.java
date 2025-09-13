public class diffSumOfEvenOddIndux {
    public static void main(String[] args) {
        int arr[] = {9,4,2,5,15,21,25,84,65,15,11,55};
        int sumE = 0;
        int sumO = 0;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]%2==0){
                sumE += arr[i];
            }
            else sumO += arr[i];
        }
        System.out.println("Deffrance b/w sum of even and odd element is : "+(sumE-sumO));
    }
}
