import java.util.*;
public class reverseQueue {
    public static void reverseQueue(Queue<Integer> q){
        Stack<Integer> s = new Stack<>();
        
        if(q.isEmpty()){
            System.out.println("Queue is Empty");
            return ;
        }
        while(!q.isEmpty()){
            s.push(q.remove());
        }
        while(!s.isEmpty()){
            q.add(s.pop());
        }
        return;
    }
    public static void main(String args[]){
        Queue<Integer> q = new LinkedList<>();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);

        reverseQueue(q);
        while(!q.isEmpty()){
            System.out.println(q.remove());
            q.peek();
        }
    }
}
