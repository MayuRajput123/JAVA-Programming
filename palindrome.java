import java.util.*;
public class palindrome {
    public static boolean palindrome(String name){
        for(int i = 0; i < name.length()/2; i++){
            int n = name.length();
            if(name.charAt(i) == name.charAt(n - 1 - i)){
                System.out.println("It is palindrome");
                return true;
            }
            else{
                System.out.println("It is not");
                return false;
            }
            
        }
        return true;
    }
    public static void main(String[] args) {
        String name = "abcdcba";
        System.out.println(name.length());
        palindrome(name);
    }
}