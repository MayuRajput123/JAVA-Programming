import java.util.*;

public class BST2 {
    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    public static void preOrder(Node root) {
        if (root == null) {
            return;
        }

        System.out.println(root.data);
        preOrder(root.left);
        preOrder(root.right);
    }

    // Method to create a balanced BST from a sorted array
    public static Node createBST(int[] arr, int st, int end) {
        if (st > end) {
            return null;
        }

        int mid = (st + end) / 2;
        Node node = new Node(arr[mid]);

        node.left = createBST(arr, st, mid - 1);
        node.right = createBST(arr, mid + 1, end);

        return node;
    }

    //ceate balanse BST
    public static Node createBST2(ArrayList<Integer> inorder , int st, int end) {
        if (st > end) {
            return null;
        }

        int mid = (st + end) / 2;
        Node node = new Node(inorder.get(mid));

        node.left = createBST2(inorder, st, mid - 1);
        node.right = createBST2(inorder, mid + 1, end);

        return node;
    }

    public static void getInorder(Node root ,ArrayList<Integer> inorder){
        if(root == null){
            return;
        }
        getInorder(root.left, inorder);
        inorder.add(root.data);
        getInorder(root.right, inorder);
    }
    public static Node balanceBST(Node root){

        ArrayList<Integer> inorder = new ArrayList<>();
        getInorder(root, inorder);

        Node newnode = createBST2(inorder, 0, inorder.size() - 1);
        return newnode;
    }

    public static void main(String[] args) {
        // int arr[] = {3, 5, 6, 8, 10, 11, 12};

        // // Creating balanced BST from sorted array
        // Node root = createBST(arr, 0, arr.length - 1);
        // preOrder(root);  // Printing in preorder traversal

        Node root = new Node( 8);

        root.left = new Node( 6);

        root.left.left = new Node( 5);

        root.left.left.left = new Node ( 3);

        root.right = new Node( 10);

        root.right.right = new Node( 11);

        root.right.right.right = new Node( 12);

        root = balanceBST(root);
        preOrder(root);

    }
}
