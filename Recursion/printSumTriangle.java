public class printSumTriangle {
    public static void printsumtriangle(int[] arr){
        if (arr.length==1) {
            System.out.println(arr[0]);
            return;
        }
        printArray(arr);

        int[] nextlevel = new int[arr.length - 1];
        for (int i = 0; i < arr.length-1; i++) {
            nextlevel[i] = arr[i] + arr[i+1];
        }
        printsumtriangle(nextlevel);
    }
    public static void printArray(int[] arr){
        for (int num : arr) {
            System.out.print(num+" ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        int[] arr = {1,4,5,6,10,11,32,45,98};
        printsumtriangle(arr);
    }
}
