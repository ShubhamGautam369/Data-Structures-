public class nextGreatestElement {
    public static void main(String[] args) {
        int[] arr = {12,2,34,60,41,49,18,28,21};
        int n = arr.length;
        int[] ans = new int[n];
        ans[n-1] = -1;

        int nge = arr[n-1];
        for (int i = n-2; i >=0; i--) {
            ans[i] = nge;
            nge = Math.max(nge, arr[i]);
        }
        for (int i : arr) {
            System.out.print(i+" ");
        }
        System.out.println();
        for (int i : ans) {
            System.out.print(i+" ");
        }
    }
}
