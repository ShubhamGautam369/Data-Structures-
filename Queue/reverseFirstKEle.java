package Queue;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

public class reverseFirstKEle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Queue<Integer> q = new LinkedList<>();
        System.out.print("Enter the value of last Kth element : ");
        int k = sc.nextInt();
        q.add( 1); 
        q.add( 2);
        q.add(3);
        q.add(4);
        q.add(5);
        System.out.println(q);
        Stack<Integer> st = new Stack<>();
        for (int i = 0; i < k; i++) {
            st.push(q.remove());
        }
        while (st.size()!=0) {
            q.add(st.pop());
        }
        for (int i = 0; i < q.size()-k; i++) {
            q.add(q.remove());
        }
       
        System.out.println(q);
    }
}
