public class arrElementReverseOrder {
    public static void printRevers(int i,int[] arr){
        if(i==arr.length) return;
        printRevers(i+1, arr);
        System.out.print(arr[i]+" ");
    }
    public static void main(String[] args) {
        int[] arr = {1,4,5,6,10,11,32,45,98};
        printRevers(0,arr);
    }
}
