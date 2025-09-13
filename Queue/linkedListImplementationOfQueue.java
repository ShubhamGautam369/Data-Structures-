package Queue;

public class linkedListImplementationOfQueue {
    public static class Node{ // user dif data type
        int val;
        Node next;
        Node (int val){
            this.val = val;
        }
    }
    public static class queueLL {
        Node head = null;
        Node tail = null;
        int size = 0;
        public void add(int val){
            Node temp = new Node(val);
            if(size==0){
                head = tail = temp;            
            }
            else{
                tail.next = temp;
                tail = temp;
            }
            size++;
        }
        public int remove(){
            if(size==0){
                System.out.println("Queue is Empty !");
                return -1;
            }
            int x = head.val;
            head = head.next;
            size--;
            return head.val;
        }
        public int peek(){
            if(size==0){
                System.out.println("Queue is Empty !");
                return -1;
            }
            return head.val;
        }
        public void disply(){
            if(size==0){
                System.out.println("Queue is Empty !");
                return;
            }
            Node temp = head;
            while (temp!=null) {
                System.out.print(temp.val + " ");
                temp = temp.next;
            }
            System.out.println();
        }
        public Boolean isEmpty(){
            if(size==0) return true;
            else return false;
        }
    }


    public static void main(String[] args) {
        queueLL q = new queueLL();
        q.add(1);
        q.add(2);   
        q.add(3);
        q.add(4);
        q.add(5);
        q.disply();
        q.remove();
        q.disply();
        System.out.println(q.peek());
        System.out.println(q.isEmpty());
    }
}
