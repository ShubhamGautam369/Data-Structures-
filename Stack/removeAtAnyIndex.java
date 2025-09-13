package Stack;
import java.util.Scanner;
import java.util.Stack;
public class removeAtAnyIndex {
       public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stack<Integer> st = new Stack<>();
        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        System.out.println(st);
        System.out.print("Enter the index number : ");
        int x = sc.nextInt();
        Stack<Integer> rt = new Stack<>();
        while (st.size()>x) {
            rt.push(st.pop());
        }
        st.pop();
        while (rt.size()>0) {
            st.push(rt.pop());
        }
        System.out.println(st);
    }
}
