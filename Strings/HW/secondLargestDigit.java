public class secondLargestDigit {
    public static void main(String[] args) {
        String s = "hfdc51hc31";
        int n = s.length();
        int smax = Integer.MIN_VALUE;
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            Math.max(max, i);  
            System.out.println(max);

        }
    }
}
