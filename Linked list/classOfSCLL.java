class scNode{
    int val;
    scNode next;
    scNode(int val){
        this.val = val;
        this.next = null;
    }
}
class SCLL{ // user difine data stractur
    scNode head;
    scNode tail;
    void print(scNode head) {
        scNode temp = head;
        while (true) {
            System.out.print(temp.val +" ");
            if(temp.next==head) break;
            temp = temp.next;
        }
    }
}
public class classOfSCLL {
    public static void main(String[] args) {
    SCLL list = new SCLL();
    scNode a = new scNode(10);
    scNode b = new scNode(20);
    scNode c = new scNode(30);
    scNode d = new scNode(40);
    scNode e = new scNode(50); 

    a.next = b;
    b.next = c;
    c.next = d;
    d.next = e;
    list.print(a);
    }
}
