import java.util.Arrays;

public class sortingSb {
    public static void main(String[] args) {
        String s = "shubham";
        char[] ch = s.toCharArray();
        Arrays.sort(ch);
        for (char ele : ch) {
            System.out.print(ele);
        }
        System.out.println();
        // thrue of string buider
        StringBuilder sb = new StringBuilder("gautam");
        char[] arr = sb.toString().toCharArray();
        Arrays.sort(arr);
        for (char ele : arr) {
            System.out.print(ele);
        }

    }
}
