import java.util.*;
public class BinarySearchTree {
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

    // Build A BST
    public static Node insert(Node root,int val){
        if(root == null){
            root = new Node(val);
            return root;
        }

        if(root.data > val){
            root.left = insert(root.left, val);
        }
        else{
            root.right = insert(root.right, val);
        }
        return root;
    }

    public static void inorder(Node root){
        if(root == null){
            return ;
        }

        inorder(root.left);
        System.out.print(root.data+" ");
        inorder(root.right);
    }

    //search in BST
    public static boolean search(Node root, int key){
        if(root == null){
            return false;
        }
        if(root.data == key){
            return true;
        }
        if(root.data > key){
            return search(root.left, key);
        }else{
            return search(root.right, key);
        }
    }

    //Delete a node

    public static Node delete(Node root,int val){
        if(root.data < val){
            root.right = delete(root.right, val);
        }
        else if(root.data > val){
            root.left = delete(root.left, val);
        }

        else{
            //case 1 = leat node
            if(root.left == null && root.right == null){
                return null;
            }
            //case2 = one child node
            if(root.left == null){
                return root.right;
            }else if(root.right == null){
                return root.left;
            }
            //case 3 = both chiledren
            Node IS =  findInorderSucc(root.right);
            root.data = IS.data;
            root.right = delete(root.right , IS.data);
        }
        return root; 
    }

    public static Node findInorderSucc(Node root){
        while (root.left != null) {
            root = root.left;
        }
        return root;
    }

    //Print in range

    public static void range(Node root, int k1, int k2){
        if(root == null){
            return;
        }
        if(root.dat >= k1 && root.data <= k2){
            range(root.left,k1,k2);
            System.out.print(root.data,k1,k2);
            range(root.right,k1,k2);
        }
        else if(root.data < k1){
            range(root.left,k1,k2);

        }else{
            range(root.right,k1,k2);
        }
    }

    //print path of leaf node
    // public static void printToleaf(Node root,ArrayList<Integer> path){
    //     if(root == null){
    //         return;
    //     }
        
    //     path.add(root.data);

    //     if(root.left == null && root.right == null){
    //         printPath(path);
    //     }

    //     printToleaf(root.left, path);
    //     printToleaf(root.right, path);
    //     path.remove(path.size() - 1);
    // }

    //public static void printPath(ArrayList<Integer> path){
        //     for(int i = 0; i < path.size(); i++){
        //         System.out.print(path.get(i)+"->");
        //     }
        //     //System.out.println(null);
        // }

    // //Valid BSt

    public static boolean isvalid(Node root , Node min, Node max){
        if(root == null){
            return true;
        }

        if(min != null && root.data <= min.data){
            return false;
        }
        else if(max != null && root.data >= max.data){
            return false;
        }
        return isvalid(root.left, min, root) && isvalid(root.right, root, max);
    }

    // Mirror of bst
    
    public static Node mirror(Node root){
        if(root == null){
            return;
        }
        Node LS = mirror(root.left);
        Node RS = mirror(root.right);

        root.left = RS;
        root.right = LS;

        return root;
    }

    public static void main(String[] args) {
        // Node root = new Node(4);
        // root.left = new Node(2);
        // root.right = new Node(5);
        // root.left.left = new Node(1);
        // root.left.right = new Node(3);
        // root.right.left = new Node(6);

        int values[] = {8,5,3,6,10,11,14};
        Node root = null;

        // for(int i = 0; i < values.length; i++){
        //     root = insert(root, values[i]);
        // }

        // inorder(root);
        // if(search(root, 6)){
        //     System.out.println("found");
        // }else{
        //     System.out.println("Not found");

        // }
        // root = delete(root, 5);
        // System.err.println();
        // inorder(root);

        // range(root,2,4);

        // printToleaf(root, new ArrayList<>());


        if(isvalid(root, null, null)){
            System.err.println("valid");
        }else{
            System.err.println("is not  valid");

        }
    }
}
