import java.util.*;
import java.util.function.IntToDoubleFunction;

public class pushbtm {
    public static void pushatbtm(Stack<Integer> s, int data){
        if(s.isEmpty()){
            s.push(data);
            return;
        }
        int top = s.pop();
        pushatbtm(s,data);//recursion
        s.push(top);
    }
    //reverse a string
    public static String reverse(String str){
        Stack<Character> s = new Stack<>();
        int idx = 0;
        while(idx < str.length()){
            s.push(str.charAt(idx));
            idx++;
        }
        StringBuilder result = new StringBuilder("");
        while(!s.isEmpty()){
            char curr = s.pop();
            result.append(curr);
        }
        str = result.toString();
        return str;
    }
    //reverse a stack
    public static void reverseStack(Stack<Integer> s){
//bc
        if(s.isEmpty()){
            return;
        }
        int top = s.pop();
        reverseStack(s);
        pushatbtm(s,top);
    }

    public static void printStack(Stack<Integer> s){
        while(!s.isEmpty()){
            System.out.println(s.pop());
        }
    }
    public static void main(String args[]){
        // Stack<Integer> s = new Stack<>();
        // s.push(1);
        // s.push(2);
        // s.push(3);
        // pushatbtm(s,4);
        // while ((!s.isEmpty())) {
        //     System.out.println(s.pop());
        // }

        // String str = "abc";
        // String result = reverse(str);
        // System.out.println(result);

        Stack<Integer> s = new Stack<>();
        s.push(1);
        s.push(2);
        s.push(3);
        
        reverseStack(s);
        printStack(s);
    }
}
