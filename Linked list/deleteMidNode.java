class myll{
    Node head;
    Node tail;
    int size;
    void insertAtTail(int val){
        Node temp = new Node(val);
        if (head==null) head = tail = temp;
        else{
            tail.next = temp;
            tail = temp;
        }
        
        size++;
    }
    void deleteAtMid(){
        if(head==null && head.next==null) System.out.println("Impossible to finde the midile eliment ");
        Node temp = head;
        for (int i = 1; i < size/2; i++) {
            temp = temp.next;
        }
        temp.next = temp.next.next;
        size--;
    }
    void display(){
        Node temp = head;
        while (temp!=null) {
            System.out.print(temp.val+" "); 
            temp = temp.next;
        }
        System.out.println();
    }
}
public class deleteMidNode {
    public static void main(String[] args) {    
       myll list = new myll();
        list.insertAtTail(5);
        list.insertAtTail(10);
        list.insertAtTail(20);
        list.insertAtTail(15);
        list.insertAtTail(30);
        list.display();
        list.deleteAtMid();
        list.display();
    }
}
