package Stack;
import java.util.Stack;
public class basicOfStack {
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        System.out.println(st.isEmpty());
        st.push(10);
        st.push(20);
        st.push(30);
        // // another methed to disply stack in sequnce wise
        // while (!st.isEmpty()) {
        //     System.out.println(st.pop());
        // }
        
        System.out.println(st);

        System.out.println(st.peek());
        System.out.println(st);
        st.pop();
        System.out.println(st);
        System.out.println(st.peek());
        System.out.println(st.size()); 
        System.out.println(st.isEmpty());

        // to access first element inserted in stack
        while (st.size()!=1) {
            st.pop();
        }
        System.out.println(st);
        System.out.println(st.size()); 
        
    }
}
