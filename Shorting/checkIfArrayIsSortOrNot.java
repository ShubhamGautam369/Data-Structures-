public class checkIfArrayIsSortOrNot {
    public static void main(String[] args) {
        int [] arr = {1,5,6,7,9,12,15};
        int n = arr.length;
        boolean flag = true;
        for (int i = 0; i < n; i++) {
            if (arr[i]<arr[i+1]) {
                flag = false;
                break;
            }
        }
        if(flag==true) System.out.println("Array is Shoted ");
        else System.out.println("Array is unshorted ");
    }
}
