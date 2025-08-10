import java.util.*;
public class DequeBasic {

    //Stack using deque
    static class Stack{
        Deque<Integer> dq = new LinkedList<>();

        public void push(int data){
            dq.addLast(data);
        }

        public int  pop(){
            return dq.removeLast();
        }
        public int peek(){
            return dq.getLast();
        }
    }

    //queue using deque
    static class Queue{
        Deque<Integer> dq = new LinkedList<>();

        public void add(int data){
            dq.addLast(data);
        }

        public int  remove(){
            return dq.removeFirst();
        }
        public int peek(){
            return dq.getFirst();
        }
    }
    public static void main(String args[]){
        
        Stack s = new Stack();
        s.push(1);
        s.push(2);
        s.push(3);
        System.out.println("Peek is "+s.peek());
        System.out.print(s.pop()); 
        System.out.print(s.pop()); 
        System.out.print(s.pop()); 

        //queue using deque
        Queue q = new Queue();
        q.add(1);
        q.add(2);
        q.add(3);
        System.out.println("Peek is "+q.peek());
        System.out.print(q.remove()); 
        System.out.print(q.remove()); 
        System.out.print(q.remove());

        
    }
}
