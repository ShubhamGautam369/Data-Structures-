public class changeAndIncreaseValue {
    public static void main(String[] args) {
        int arr[] = {9,4,2,5,15,21,25,84,65,15,11,55};
        
        for (int ele : arr) {
            System.out.print(ele+" ");

        }
        System.out.println();
        for (int i = 0; i < arr.length; i++) {
            if(i%2==0){
                arr[i] += 10;
            }
            else arr[i] *= 2;
        }
        for (int ele : arr) {
            System.out.print(ele+" ");

        }
    }
    
}