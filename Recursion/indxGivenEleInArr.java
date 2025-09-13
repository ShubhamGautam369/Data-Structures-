public class indxGivenEleInArr {
    public static void print(int i,int target, int[] arr){ 
        if(i==arr.length) return;
        System.out.print(arr[i]+" ");
        print(i+1,26, arr);
        if(arr[i]==target){
            System.out.println();
            System.out.println("Index number of target element is : "+i);
        }
    }
    public static void main(String[] args) {
        int[] arr = {4,9,12,24,26,34,51,62};
        int target = 26;
        print(0,26,arr);
    }
}
