import java.util.*;
//import java.util.ArrayList;

public class StackBasic {
    // //Implementation of stack by Al
    // static class Stack{
    //     static ArrayList<Integer> list = new ArrayList<>();
    //     public static boolean isEmpty(){
    //         return list.size() == 0;
    //     }

    //     //push
    //     public static void push(int data){
    //         list.add(data);
    //     }

    //     //Pop
    //     public static int pop(){
    //         if(isEmpty()){
    //             return -1;
    //         }
    //         int top = list.get(list.size() - 1);
    //         list.remove(list.size() - 1);
    //         return top;
    //     }


    //     //peek
    //     public static int peek(){
    //         if(isEmpty()){
    //             return -1;
    //         }
    //         return list.get(list.size() - 1);
    //     }
    // }

    // //Implementation of Stack by LL

    // static class Node{
    //     int data;
    //     Node next;
    //     Node(int data){
    //         this.data = data;
    //         this.next = null; 
    //     }
    // }

    // static class Stackb{
    //     static Node head = null;
    //     //empty
    //     public static boolean isEmpty(){
    //         return head == null;
    //     }

    //     //push
    //     public static void push(int data){
    //         Node newnode = new Node(data);
    //         if(isEmpty()){
    //             head = newnode;
    //             return;
    //         }
    //         newnode.next = head;
    //         head = newnode;

    //     }

    //     //Pop
    //     public static int pop(){
    //         if(isEmpty()){
    //             return -1;
    //         }
    //         int top = head.data;
    //         head = head.next;
    //         return top;
    //     }

    //      //peek
    // public static int peek(){
    //     if (isEmpty()) {
    //         return -1;
    //     }
    //     return head.data;
    // }
    // }

   
    

    public static void main(String args[]){
        // Stack s = new Stack();
        // s.push(1);
        // s.push(2);
        // s.push(3);

        // while ((!s.isEmpty())) {
        //     System.out.println(s.peek());
        //     s.pop();
        // }

        //Stackb st = new Stackb();
        Stack<Integer> st = new Stack<>();
        st.push(1);
        st.push(2);
        st.push(3);

        while ((!st.isEmpty())) {
            System.out.println(st.peek());
            st.pop();
        }
    }
}
