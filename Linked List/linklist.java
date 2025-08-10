import java.util.LinkedList;

public class linklist{

    public static class Node{
        int data;
        Node next;
        public Node(int data){
            this.data = data;
            this.next = null;
        }
    }
    public static Node head;
    public static Node tail;
    public static int size;

    //Operations
    
    public void addfirst(int data){
        //1) create new node
        Node newNode = new Node(data);
        size++;
        if(head == null){
            head = tail = newNode;
            return;
        }
        //2)newNode next = head
        newNode.next = head;//link

        //3)head = newNode
        head = newNode;
    }

    public void addLast(int data){
        Node newNode  = new Node(data);
        size++;
        if(head == null){
            head = tail = newNode;
            return;
        }
        tail.next = newNode;
        tail = newNode;
    }

    public void printlinkedlist(){
        Node temp = head;
        while(temp != null){
             System.out.print(temp.data+" -> ");
             temp = temp.next;
        }
        System.out.print("null");
        System.out.println();
    }
    public void add(int idx,int data){
        if(idx == 0){
            addfirst(data);
            return;
        }
        Node newNode = new Node(data);
        size++;  
        Node temp = head;
        int i = 0;

        while(i < idx - 1){
            temp = temp.next;
            i++;
        }

        newNode.next = temp.next;
        temp.next = newNode;
    }

    //remove in linked list
    //Remove first
    public int removeFirst(){
        if(size == 0){
            System.out.println("LL is Empty");
            return Integer.MIN_VALUE;
        }
        else if(size == 1){
            int val = head.data;
            head = tail = null;
            size = 0;
            return val;
        }
        int val = head.data;
        head = head.next;
        size--;
        return val;
    }

    //Remove last
    public int removeLast(){
        if(size == 0){
            System.out.println("LL is Empty");
            return Integer.MIN_VALUE;
        }
        else if(size == 1){
            int val = tail.data;
            tail = head = null;
            size = 0;
            return val;
        }
        //prev = size - 2 
        Node prev = head;
        for(int i = 0; i <size-2; i++){
            prev = prev.next;
        }
        int val = prev.next.data; //tail.data
        prev.next = null;
        tail = prev;
        size--;
        return val;
    }

    //search in linkedlist
    public int search(int key){
        Node temp = head;
        int i = 0;

        while(temp != null){
            if(temp.data == key){
                return i ; 
            }
            temp = temp.next;
            i++;
        }
        return -1;
    }
    public int helper(Node head, int key){
        if(head == null){
            return -1;
        }
        if(head.data == key){
            return 0;
        }
        int idx = helper(head.next, key);
        if(idx == -1){
            return -1;
        }
        return idx +1;
    }
    public int recursiveSearch(int key){
        return helper(head, key);
    }

    
    //Revrse the linlked list

    public void Revrse(){
        Node prev = null;
        Node curr = tail = head;
        Node next;

        while(curr != null){
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        head = prev;
    }

    //4)find and remove nth node from end
    public void delete(int n){
        //cal size 
        int sz = 0;
        Node temp = head;
        while (temp != null) {
            temp = temp.next;
            sz++;
        }

        if(n == sz){
            head = head.next;//remove first node
            return;
        }

        int i = 1;
        int itofind = sz -n;
        Node prev = head;
        while(i < itofind){
            prev = prev.next;
            i++;
        }
        prev.next = prev.next.next;
        return;
    }

    //find middle node
    public Node findMid(Node head){//helper
        Node fast = head;
        Node slow = head;
        while(fast != null && fast.next != null){
            slow = slow.next;//+1
            fast = fast.next.next;//+2
        }
        return slow;
    }

    //check linkedlisrt is palindrome

    public boolean checkpalindrome(){
        if(head == null || head.next == null){
            return true;
        }
        //1)find mid
        Node midnode = findMid(head);

        //2)reverse 2nd half
        Node prev = null;
        Node curr = midnode;
        Node next;

        while(curr != null){
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr =next;
        }
        Node right = prev;//right half head
        Node left = head;

        //3)check left half == right half
        while(right != null){
            if(left.data != right.data){
                return false;
            }
            left = left.next;
            right = right.next;
        }
        return true;
    }

    //Detect loop in LL
    public static boolean iscycle(){
        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if(slow == fast){
                return true;
            }
        }
        return false;
    }

    //Remove loop from LL
    public static void removeCycle(){
        //detect cycle;
        Node slow = head;
        Node fast = head;
        boolean cycle = false;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
           
            if(slow == fast){
                cycle = true;
                break;
            }
            
        }
        if(cycle == false){
            return;
        }
        
        //find meeting point
        slow = head;
        Node prev = null;//last node
        while(slow != fast){
            prev = fast;
            slow = slow.next;
            fast = fast.next;
        }

        //remove loop
        prev.next = null;
    }
    
    public static void main(String[] args) {
        // linklist l1 = new linklist();
        // l1.printlinkedlist();

        // l1.addfirst(2);
        // l1.printlinkedlist();

        // l1.addfirst(1);
        // l1.printlinkedlist();

        // l1.addLast(2);
        // l1.printlinkedlist();

        // l1.addLast(1);
        // l1.printlinkedlist();
        // //l1.add(2,9);
        // l1.printlinkedlist();
        // System.out.println(l1.size);
        // l1.removeFirst();
        // l1.printlinkedlist();

        // l1.removeLast();
        // l1.printlinkedlist(); 
        // System.out.println(l1.search(9));
        // System.out.println(l1.recursiveSearch(10));
        // l1.Revrse();
        // l1.printlinkedlist();
        // l1.delete(3);
        // l1.printlinkedlist();
       //System.out.println( l1.checkpalindrome());

       head = new Node(1);
       Node temp = new Node(2);
       head.next = temp;
       head.next.next = new Node(3);
       head.next.next.next = temp;
       System.out.println(iscycle());
       removeCycle();
       System.out.println(iscycle());



        
    }
}