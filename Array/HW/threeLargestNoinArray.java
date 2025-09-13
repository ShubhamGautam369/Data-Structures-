public class threeLargestNoinArray {
    public static void main(String[] args) {
        int [] arr = {9,4,2,5,15,21,25,84,65,15,11,55};
        int n = arr.length;
        int maxno = Integer.MIN_VALUE; // maximam number
        int smaxno = Integer.MIN_VALUE; //second maximan number 
        int tmaxno = Integer.MIN_VALUE; //third maximam number

        for (int i = 0;i<n;i++) {
            maxno = Math.max(maxno, arr[i]);
        }
        for (int i = 0; i < n; i++) {
            if(arr[i]!=maxno)
            smaxno = Math.max(smaxno, arr[i]);
        }
        for (int i = 0; i < n; i++) {
            if(arr[i]!=maxno && arr[i]!=smaxno)
            tmaxno = Math.max(tmaxno, arr[i]);
        }
        System.out.println("Three lagest number is :-");
        System.out.println("First is :-"+maxno);
        System.out.println("Second is :-"+smaxno);
        System.out.println("Third is :-"+tmaxno);

    }
}
