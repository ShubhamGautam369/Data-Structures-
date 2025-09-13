package Queue;

public class circulerQueueInArray {
    public static class Cqa{
        int front = -1;
        int rear = -1;
        int size = 0;
        int arr[] = new int[6];
        int n = arr.length;
        public void add(int x){
            if(size==n){
                System.out.println("Queue is full");
                return;
            }
            else if (size==0) {
                front = rear = 0;
                arr[0] = x;
            }
            else if (rear < n-1) {
                arr[++rear] = x;
            }
            else if (rear==n-1) {
                rear = 0;
                arr[0] = x;
            }
            size++;
        }
        public int remove(){
            if(size==0){
                System.out.println("Queue is Empty ");
                return -1;
            }
            else if (front==n-1) {
                int val = arr[front];
                front = 0;
                size--;
                return val;

            }
            else {
                int val = arr[front];
                front++;
                size--;
                return val;
            }
        }
        
        public int peek(){
            if(size==0){
                System.out.println("Queue is empty !");
                return -1;
            }
            else return arr[rear];
        }

        public void disply(){
            if(size==0){
                System.out.println("Queue is Empty !");
                return;
            }
            else if (front<=rear) {
                for (int i = front; i <= rear; i++) {
                    System.out.print(arr[i]+" ");
                }
            }
            else{
                for (int i = front; i < n-1; i++) {
                    System.out.print(arr[i]+" ");
                }
                for (int i = 0; i < rear; i++) {
                    System.out.print(arr[i]+" ");
                }
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        Cqa q = new Cqa();
        q.add(1);
        q.add(2);
        q.remove();
        q.add(3);
        q.add(4);
        q.add(5);
        q.add(6);
        q.disply();
        q.remove();
        q.disply();
        System.out.println(q.peek());
        System.out.println(q.size);
    }
}
