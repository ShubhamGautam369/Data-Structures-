package Stack;
public class lLImplementation {
    public static class Node{
        int val;
        Node next;
        Node (int val){
            this.val = val;
        }
    }
    public static class llStack {
        Node head = null;
        int size = 0;

        void push(int x){
            Node temp = new Node(x);
            temp.next = head;
            head = temp;
            size++;
        }
        int pop(){
            if(head==null){
                System.out.println("Stack is Empty !");
                return -1;
            }
            int x = head.val;
            head = head.next;
            return x;
        }
        int peek(){
            if(head==null){
                System.out.println("Stack is Empty !");
                return -1;
            }
            return head.val;
        }
        void displayrec(Node h){
            if(h==null) return;
            displayrec(h.next);
            System.out.print(h.val+" ");
        }
        void display(){
            displayrec(head);
            System.out.println();
        }
        void displayrev(){
            Node temp = head;
            while (temp!=null) {
                System.out.print(temp.val+" ");
                temp = temp.next;
            }
            System.out.println();
        }
        boolean isEmpty(){
            if(size==0) return true;
            else return false;
        }
        int size(){
            return size;
        }
        
    }
    public static void main(String[] args) {
        llStack st = new llStack();
         st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        st.push(50);       
        System.out.println( st.isEmpty());
        st.display();
        st.displayrev();
        st.pop();
        st.display();
        System.out.println(st.size());
        st.push(60);
        st.push(70);
    }
}
