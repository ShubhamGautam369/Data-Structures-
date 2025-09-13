package Stack;
import java.util.Stack;
public class copyElement {
    public static void main(String[] args) {
        Stack<Integer> stk = new Stack<>();
        stk.push(10);
        stk.push(20);
        stk.push(30);
        stk.push(40);
        System.out.println(stk);

        Stack<Integer> st_temp = new Stack<>();
        while (!stk.isEmpty()) {
            st_temp.push(stk.pop());
        }
        System.out.println(st_temp+"  // temp stack");
        Stack<Integer> st_final = new Stack<>();
        while (!st_temp.isEmpty()) {
            st_final.push(st_temp.pop());
        }
        System.out.println(st_final);
    }
}
