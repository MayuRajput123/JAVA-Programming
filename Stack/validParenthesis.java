import java.util.*;


public class validParenthesis {
    
    public static boolean isvalid(String str){
        Stack<Character> s = new Stack<>();

        for(int i = 0 ; i <str.length(); i++){
            char ch = str.charAt(i);

            if(ch == '(' || ch == '{' ||ch == '[' ){
                s.push(ch);
            }
            else{
                //clsosing tag
                if(s.isEmpty()){
                    return false;
                }
                if((s.peek() == '(' && ch ==')')
                ||(s.peek() == '{' && ch =='}')
                ||(s.peek() == '[' && ch ==']')) {
                    s.pop();
                }
                else{
                    return false;
                }
            }
        }

        if(s.isEmpty()){
            return true;
        }
        else{
            return false;
        }
    }

    //Duplicate parenthesis

    public static boolean duplicateParenthesis(String str){

        Stack<Character> s = new Stack<>();
        for(int i = 0; i < str.length();i++){
            char ch = str.charAt(i);
            //closing
            {
                if(ch == ')'){
                    int count = 0;
                    while(s.peek() != '('){
                        s.pop();
                        count++;
                    }
                    if(count < 1){
                        return true;
                    }
                    else{
                        s.pop();//opening pair
                    }

                }else{
                    //opening ,operator oprands
                    s.push(ch);
                }
            }
         
        }
        return false;
    }
    public static void main (String args[]){
        String str = "(({[]})))";
        System.out.println(isvalid(str));
        String str1 = "((a+b))";
        String str2 = "(a-b)";
        System.out.println(duplicateParenthesis(str1));
    }
}
