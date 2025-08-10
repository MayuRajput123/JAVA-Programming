import java.rmi.StubNotFoundException;
import java.util.*;
import java.util.concurrent.PriorityBlockingQueue;


public class priorityQueue {
    static class student implements Comparable<student> {
        String name;
        int rank;

        public student(String name, int rank){
            this.name = name;
            this.rank = rank;
        }
        @Override
        public int compareTo(student s2){
            return this.rank - s2.rank;
        }
    }
    public static void main(String[] args) {
        PriorityQueue<student> pq = new PriorityQueue<>();
        pq.add(new student("a", 4));
        pq.add(new student("b", 2));
        pq.add(new student("a", 1));

        while (!pq.isEmpty()) {
            System.out.println(pq.peek().name+" ->"+pq.peek().rank);
             pq.remove();
        }
    }
}
