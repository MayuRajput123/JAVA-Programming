import java.util.*;
public class AVLTree {
    static class Node {
        int data, height;
        Node left, right;

        Node(int data) {
            this.data = data;
            this.height = 1;
        }
    }

    static class AVL {
        Node root;

        // Get height of a node
        int height(Node node) {
            if (node == null) {
                return 0;
            }
            return node.height;
        }

        // Get balance factor of a node
        int getBalance(Node node) {
            if (node == null) {
                return 0;
            }
            return height(node.left) - height(node.right);
        }

        // Right Rotate
        Node rightRotate(Node y) {
            Node x = y.left;
            Node T2 = x.right;

            // Perform rotation
            x.right = y;
            y.left = T2;

            // Update heights
            y.height = Math.max(height(y.left), height(y.right)) + 1;
            x.height = Math.max(height(x.left), height(x.right)) + 1;

            return x;
        }

        // Left Rotate
        Node leftRotate(Node x) {
            Node y = x.right;
            Node T2 = y.left;

            // Perform rotation
            y.left = x;
            x.right = T2;

            // Update heights
            x.height = Math.max(height(x.left), height(x.right)) + 1;
            y.height = Math.max(height(y.left), height(y.right)) + 1;

            return y;
        }

        // Insert a node
        Node insert(Node node, int data) {
            if (node == null) {
                return new Node(data);
            }

            if (data < node.data) {
                node.left = insert(node.left, data);
            } else if (data > node.data) {
                node.right = insert(node.right, data);
            } else {
                return node; // Duplicates are not allowed
            }

            // Update the height of the current node
            node.height = Math.max(height(node.left), height(node.right)) + 1;

            // Get the balance factor
            int balance = getBalance(node);

            // Balance the tree
            // Left Left Case
            if (balance > 1 && data < node.left.data) {
                return rightRotate(node);
            }

            // Right Right Case
            if (balance < -1 && data > node.right.data) {
                return leftRotate(node);
            }

            // Left Right Case
            if (balance > 1 && data > node.left.data) {
                node.left = leftRotate(node.left);
                return rightRotate(node);
            }

            // Right Left Case
            if (balance < -1 && data < node.right.data) {
                node.right = rightRotate(node.right);
                return leftRotate(node);
            }

            return node;
        }

        // Delete a node
        Node delete(Node root, int data) {
            if (root == null) {
                return root;
            }

            if (data < root.data) {
                root.left = delete(root.left, data);
            } else if (data > root.data) {
                root.right = delete(root.right, data);
            } else {
                // Node with one child or no child
                if ((root.left == null) || (root.right == null)) {
                    Node temp = (root.left != null) ? root.left : root.right;

                    // No child case
                    if (temp == null) {
                        root = null;
                    } else {
                        root = temp;
                    }
                } else {
                    // Node with two children
                    Node temp = minValueNode(root.right);
                    root.data = temp.data;
                    root.right = delete(root.right, temp.data);
                }
            }

            if (root == null) {
                return root;
            }

            // Update height
            root.height = Math.max(height(root.left), height(root.right)) + 1;

            // Get balance
            int balance = getBalance(root);

            // Balance the tree
            // Left Left Case
            if (balance > 1 && getBalance(root.left) >= 0) {
                return rightRotate(root);
            }

            // Left Right Case
            if (balance > 1 && getBalance(root.left) < 0) {
                root.left = leftRotate(root.left);
                return rightRotate(root);
            }

            // Right Right Case
            if (balance < -1 && getBalance(root.right) <= 0) {
                return leftRotate(root);
            }

            // Right Left Case
            if (balance < -1 && getBalance(root.right) > 0) {
                root.right = rightRotate(root.right);
                return leftRotate(root);
            }

            return root;
        }

        // Get the node with the smallest value
        Node minValueNode(Node node) {
            Node current = node;
            while (current.left != null) {
                current = current.left;
            }
            return current;
        }

        // In-order traversal
        void inOrder(Node node) {
            if (node != null) {
                inOrder(node.left);
                System.out.print(node.data + " ");
                inOrder(node.right);
            }
        }
    }

    public static void main(String[] args) {
        AVL tree = new AVL();

        // Insert nodes
        tree.root = tree.insert(tree.root, 10);
        tree.root = tree.insert(tree.root, 20);
        tree.root = tree.insert(tree.root, 30);
        tree.root = tree.insert(tree.root, 40);
        tree.root = tree.insert(tree.root, 50);
        tree.root = tree.insert(tree.root, 25);

        // Print in-order traversal
        System.out.println("In-order traversal of the AVL tree:");
        tree.inOrder(tree.root);

        // Delete a node
        tree.root = tree.delete(tree.root, 40);

        // Print in-order traversal after deletion
        System.out.println("\nIn-order traversal after deletion:");
        tree.inOrder(tree.root);
    }
}
