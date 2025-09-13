public class sumOfArrays {

    public static void main(String[] args) {

        int arr[] = {2,4,2,5,15,21,25,84,65,15,11,55};
        int sum = 0;
        for(int i=0;i<arr.length;i++){
            sum += arr[i];
        }
        System.out.println(sum);

    }
}
