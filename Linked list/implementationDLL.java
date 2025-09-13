class DLL{
    dNode head;
    dNode tail;
    int size;
    void display(){
        dNode temp = head;
        while (temp!=null) {
            System.out.print(temp.val+" ");
            temp = temp.next;
        }
        System.out.println();
    }
    void insertAtTail(int val){
        dNode temp = new dNode(val);
        if(size==0) head = tail = temp;
        else{
            tail.next = temp;
            temp.prev = tail;
            tail = temp;
        }
        size++;
    }
    void insertAtHead(int val){
        dNode temp = new dNode(val);
        if(size==0) head = tail = temp;
        else{
            head.prev = temp;
            temp.next = head;
            head = temp;
        }
        size ++;
    }
    void insert(int val,int idx){
        if(idx==0){
            insertAtHead(val);
            return;
        }
        if(idx==size){
            insertAtTail(val);
            return;
        }
        if(idx>size){
            System.out.println("Invalid index !!");
            return;
        }
        dNode temp = new dNode(val);
        dNode x = head;
        for(int i = 0;i<=idx-1;i++){
            x = x.next;
        }
        dNode y = x.next;
        x.next = temp; temp.prev = x;
        y.prev = temp; temp.next = y;
        size++;
    }
    void deleteAtHead() throws Error{
        if(head==null) 
            throw new Error("list is empty");
        head = head.next;
        head.prev = null;
        size--;
    }
    void deleteAtTail() throws Error{
        if(head==null) 
            throw new Error("list is empty");
        tail = tail.prev;
        tail.next = null;
        size--;
    }
    void delete(int idx) throws Error{
        if (idx==0) {
            deleteAtHead();
            return;
        }
        if (idx==size) {
            deleteAtTail();
            return;
        }
        if (idx<0 || idx>=size)
            throw new Error ("Invalid index !!");
        
        dNode temp = head;
        for(int i = 1;i<=idx-1;i++){
            temp = temp.next;
        }
        temp.next = temp.next.next;
        temp = temp.next;
        temp.prev = temp.prev.prev;
        size--;
    }
    int get(int idx){
        if(idx==size-1) return tail.val;
        if(idx>=size || idx<0){
            System.out.println("invailed index !!");
            return -1;
        }
        dNode temp = head;
        for(int i=1;i<=idx;i++){
            temp = temp.next;
        }
        return temp.val;
 
    }
    void set(int idx,int val){
        if(idx==size-1) tail.val = val;
        if(idx<0 || idx>=size){
            System.out.println("Invailed index !!");
        }
        dNode temp = head;
        for(int i = 1;i<=idx;i++){
            temp = temp.next;
        }
        temp.val = val;
    }
}
public class implementationDLL {
   public static void main(String[] args) {
    DLL list = new DLL();
    list.insertAtTail(10);
    list.insertAtTail(20);
    list.insertAtTail(30);
    list.insertAtTail(40);

    list.insertAtTail(50);
    list.display();    
    list.insertAtHead(5);
    list.display();    

    System.out.println(list.size);
    list.display();
    list.insert(55, 3);
    list.deleteAtHead();
    list.deleteAtTail();
    list.display();
    list.delete(2);
    list.display();
    System.out.println(list.get(3));
    list.display();
    list.set(2,35);
    list.display();

   }

}
