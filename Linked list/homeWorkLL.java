class myll{
    Node head;
    Node tail;
    int size;

    void insertAtHead(int val){
        Node temp = new Node(val);
        if (head==null) head = tail = temp;
        else{
            temp.next = head;
            head = temp;
        }
        size++;
    }
    void insertAtTail(int val){
        Node temp = new Node(val);
        if (head==null) head = tail = temp;
        else{
            tail.next = temp;
            tail = temp;
        }
        
        size++;
    }
    void insert(int idx,int val){
        if (idx==0) {
            insertAtHead(val);
            return;
        }
        if (idx==size-1){
            insertAtTail(val);
            return;
        }
        if (idx>size||idx<0) {
            System.out.println("Invailed index!");
            return;
        }
        Node temp = new Node(val);
        Node x = head;
        for(int i=1;i<=idx-1;i++){
            x = x.next;
        }
        temp.next = x.next;
        x.next = temp;
        size++;
    }
    int get(int idx){
        if(idx==size-1) return tail.val;
        if(idx>size || idx<0){
            System.out.println("invailed index");
            return -1;
        }
        Node temp = head;
        for(int i=1;i<=idx;i++){
            temp = temp.next;
        }
        return temp.val;
    }
    void set(int idx,int val){
        if(idx==size) tail.val = val;
        if(idx>size || idx<0)  {
            System.out.println("invailed index");
        }  
        Node temp = head;
        for(int i=1;i<=idx;i++){
            temp = temp.next;
        }
        temp.val = val;
    }
    void deleteAtHead(){
        if(head==null) System.out.println("List is empty !");
        head = head.next;
        size--;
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
    void delete(int idx){
        if(head==null) System.out.println("List is empty !");
        if(idx==0) deleteAtHead();
        Node temp = head;
        for(int i=1;i<=idx-1;i++){
            temp = temp.next;
        }
        if(temp.next==tail)   tail = temp;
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

public class homeWorkLL {
    public static void main(String[] args) {
        myll list = new myll();
        list.insertAtHead(5);
        list.insertAtTail(10);
        list.insertAtTail(20);
        list.insertAtTail(30);
        list.insert(1, 15);
        System.out.println(list.get(3));
        list.set(2, 150);
        list.display();
        list.deleteAtHead();
        list.display();
        list.delete(3);
        list.display();
        list.deleteAtMid();
        list.display();
        System.out.println("Size of linked list is : "+list.size);


    }
}