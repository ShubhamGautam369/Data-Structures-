package Queue;

public class circulerQueueInLL {
    public static class Node{// user dif data type
        int val;
        Node next;
        Node(int val){
            this.val = val;
        }
    }
    public static class Cqll{
        Node head = null;
        Node tail = null;
        int size = 0;
        public void add(int val){
            Node temp = new Node(val);
            if (size==0) {
                head = tail = temp;
            }
            else{
                tail.next = temp;
                tail = tail.next;
                tail.next = head;
            }
            size++;
        }
        public int remove(){
            if(size==0){
                System.out.println("Queue is Empty !");
                return -1;
            }
            else{
                int x = head.val;
                head = head.next;
                tail.next = head;
                size--;
                return x;
            }
        }
        public void disply(){
            if(size==0){
                System.out.println("Queue is Empty !");
                return;
            }
            Node temp = head;
            while (true) {
                System.out.print(temp.val + " ");
                temp = temp.next;
                if (temp==head) break;               
            }
            System.out.println();
        }

    }
    public static void main(String[] args) {
        Cqll q = new Cqll();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);
        System.out.println(q.size);
        q.disply();
        q.remove();
        q.disply();
    }
}
