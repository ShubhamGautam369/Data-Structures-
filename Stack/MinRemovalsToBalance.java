package Stack;
import java.util.*;
public class MinRemovalsToBalance {
    public static int minRemovals(String str) {
        Stack<Character> st = new Stack<>();
        int removals = 0;

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (ch == '(') {
                st.push(ch);
            } else if (ch == ')') {
                if (!st.isEmpty() && st.peek() == '(') {
                    st.pop(); // Found a matching pair
                } else {
                    removals++; // No matching opening bracket
                }
            }
        }

        // Remaining '(' in stack are unmatched
        removals += st.size();

        return removals;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        System.out.println(minRemovals(str));
    }
}

