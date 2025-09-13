package Queue;

import java.util.*;

public class reverseLastKthEle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Queue<Integer> q = new LinkedList<>();
        System.out.print("Enter the value of first Kth element : ");
        int k = sc.nextInt();
        q.add(1); 
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);
        System.out.println(q); // {1,2,3,4,5}
        Stack<Integer> st = new Stack<>();
        for (int i = 0; i < q.size()-k; i++) {
            q.add(q.poll());
        }
        // {4,5,1,2,3}
        for (int i = 0; i < k; i++) {
            st.push(q.poll());
        }
        // {1,2,3}
        while (st.size()!=0) {
            q.add(st.pop());
        }
        System.out.println(q);// {1,2,3,4,5}

    }
}
