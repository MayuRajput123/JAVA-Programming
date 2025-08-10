class mergesortinll {

    // Define Node class
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    Node head;

    // Method to find the middle of the linked list
    private Node getMid(Node head) {
        if (head == null || head.next == null) {
            return head; // Base case for single or empty list
        }

        Node slow = head;
        Node fast = head.next; // Start fast one step ahead for proper split

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow; // Return the node before the start of the right half
    }

    // Recursive Merge Sort function
    public Node mergeSort(Node head) {
        if (head == null || head.next == null) { // Base case
            return head;
        }

        // Find the midpoint and split the list
        Node mid = getMid(head);
        Node rightHead = mid.next; // Right half starts here
        mid.next = null;           // Terminate left half

        // Recursive calls for left and right halves
        Node sortedLeft = mergeSort(head);
        Node sortedRight = mergeSort(rightHead);

        // Merge the sorted halves
        return merge(sortedLeft, sortedRight);
    }

    // Merge two sorted linked lists
    private Node merge(Node left, Node right) {
        Node dummy = new Node(-1); // Dummy node to simplify merging
        Node current = dummy;

        while (left != null && right != null) {
            if (left.data <= right.data) {
                current.next = left;
                left = left.next;
            } else {
                current.next = right;
                right = right.next;
            }
            current = current.next;
        }

        // Attach any remaining nodes
        if (left != null) {
            current.next = left;
        }
        if (right != null) {
            current.next = right;
        }

        return dummy.next; // Return the merged list starting from the first real node
    }

    // Helper method to add a node at the front of the list
    public void addFirst(int data) {
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;
    }

    // Helper method to print the linked list
    public void printList() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    // Zigzag LinkedList
    public void zigzag() {
        if (head == null || head.next == null) {
            return; // Nothing to do for empty or single-node list
        }

        // Find the mid
        Node mid = getMid(head);

        // Reverse the second half
        Node curr = mid.next;
        mid.next = null; // Split the list
        Node prev = null;
        Node next;

        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        // Alternate merging left and right halves
        Node left = head;
        Node right = prev;
        Node nextL, nextR;

        while (left != null && right != null) {
            nextL = left.next;
            nextR = right.next;

            left.next = right;
            right.next = nextL;

            left = nextL;
            right = nextR;
        }
    }

    // Main method to test the code
    public static void main(String[] args) {
        mergesortinll list = new mergesortinll();

        // Add elements to the list
        list.addFirst(5);
        list.addFirst(3);
        list.addFirst(8);
        list.addFirst(2);
        list.addFirst(1);
        list.addFirst(6);

        // Original list
        System.out.println("Original List:");
        list.printList();

        // Zigzag the list
        list.zigzag();

        // Zigzagged list
        System.out.println("ZigZagged List:");
        list.printList();
    }
}
