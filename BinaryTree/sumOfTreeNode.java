package BinaryTree;
import Queue.displayQueue;
public class sumOfTreeNode {

    public static void main(String[] args) {
        // Create a sample binary tree
        Node a = new Node(1);
        Node b = new Node(2);
        Node c = new Node(3);
        Node d = new Node(4);
        Node e = new Node(5);
        Node f = new Node(6);

        a.left = b; a.right = c;
        b.left = d; b.right = e;
        c.right = f;
        display(a);
        int sum = sumOfNodes(a);
        System.out.println();
        System.out.println("Sum of all tree nodes: " + sum);

    }

    public static int sumOfNodes(Node node) {
        if (node == null) {
            return 0; // Base case: if the node is null, return 0
        }
        return node.val + sumOfNodes(node.left) + sumOfNodes(node.right);
    }
    public static void display(Node root){
        if (root==null)  return;
        System.out.print(root.val+" ");
        display(root.left);
        display(root.right);
    }
}
