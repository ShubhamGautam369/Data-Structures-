package Stack;
import java.util.Stack;
public class reverseStackRecursively {
    public static void displayRevers(Stack<Integer> st) {
        if(st.isEmpty()) return;
        int top = st.pop();
        System.out.print(top+" ");
        displayRevers(st); 
        st.push(top);
    }     

    public static void displayRec(Stack<Integer> st) {
        if(st.isEmpty()) return;
        int top = st.pop();
        displayRec(st); 
        System.out.print(top+" ");
        st.push(top);
    }
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        displayRevers(st);
        System.out.println();
        displayRec(st);
    }
}
