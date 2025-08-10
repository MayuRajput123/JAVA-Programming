import java.util.*;

public class trie {
    static class Node{
        Node children[] = new Node[26];
        boolean eow = false;

        Node(){
            for(int i =0 ; i < 26; i++){
                children[i] = null;
            }
        }
    }

    public static Node root = new Node();

    public static void insert(String word){
        Node curr = root;
        for(int l = 0; l <word.length(); l++){
            int idx = word.charAt(l) - 'a';
            if(curr.children[idx] == null){
                curr.children[idx] = new Node();
            }
            curr = curr.children[idx];
        }
        curr.eow = true;
    }

    public static boolean search(String key){
        Node curr = root;
        for(int l = 0; l <key.length(); l++){
            int idx = key.charAt(l) - 'a';
            if(curr.children[idx] == null){
                return false;          
            }
            curr = curr.children[idx];
        }
        return curr.eow = true;
    }


    public static void main(String[] args) {
        String words[] = {"the","a","there","their","any","thee"};
        for(int i = 0; i < words.length; i++){
            insert(words[i]);
        }
        System.out.println(search("thee"));
    }
}
