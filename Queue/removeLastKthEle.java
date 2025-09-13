package Queue;
import java.util.*;
public class removeLastKthEle{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Queue<Integer> q = new LinkedList<>();
        System.out.print("Enter the value of last Kth element : ");
        int k = sc.nextInt();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);
        System.out. println(q); //{1,2,3,4,5}
        for (int i = 0; i < q.size()-k; i++) {
            q.add(q.poll());
        } 
        //{3,4,5,1,2}
        for (int i = 0; i < k; i++) {
            q.remove();
        }
        System.out.println(q);//{1,2}
    }
}