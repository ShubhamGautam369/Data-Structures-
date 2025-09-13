public class countElementGreaterThenX {
    public static void main(String[] args) {
        int [] arr = {9,4,2,5,15,21,25,84,65,15,11,55};
        int x = 15;
        int gtx = 0;

        for (int i = 0; i < arr.length; i++) {
            if(arr[i]>x) {
                gtx++;
                System.out.print(arr[i]+" ");
            }
        }
        System.out.println();
        System.out.println("Number of element those greater then x is : "+gtx);
    }    
}
