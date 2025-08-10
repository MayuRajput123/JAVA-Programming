import java.util.*;

public class wordbreakPrb {
    static class Node{
        Node children[] = new Node[26];
        boolean eow = false;
        int freq;

        public Node(){
            for(int i =0 ; i < 26; i++){
                children[i] = null;
            }
            freq = 1;
        }
    }
    public static Node root = new Node();

    public static void insert(String word){
        Node curr = root;
        for(int l = 0; l <word.length(); l++){
            int idx = word.charAt(l) - 'a';
            if(curr.children[idx] == null){
                curr.children[idx] = new Node();
            }else{
                curr.children[idx].freq++;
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


    public static boolean wordbreak(String key){
        if(key.length() == 0){
            return true;
        }
        for(int i = 1; i <= key.length(); i++){
            if(search(key.substring(0,i)) && wordbreak(key.substring(i))){
                return true;
            }
        }
        return false;
    }

    //prefix problem

    public static void  findprefix(Node root,String ans){
        if(root == null){
            return;
        }


        if(root.freq == 1){
            System.out.println(ans);
            return;
        }

        for(int i = 0 ; i<root.children.length; i++){
            if(root.children[i] != null){
                findprefix(root.children[i], ans+(char)(i+'a'));
            }
        }
    }

    //start with prb

    public static boolean startWith(String prefix){
        Node curr = root;
        for(int i = 0; i <prefix.length(); i++){
            int idx = prefix.charAt(i) - 'a';
            if(curr.children[idx] == null){
                return false;
            }  
            curr = curr.children[idx];
        }
        return true;
    }

    //count unique substring

    public static int countNode(Node root ){
        if(root == null){
            return 0;
        }
        int count = 0;
        for(int i = 0 ; i < 26 ; i++){
            if(root.children[i] != null){
                count += countNode(root.children[i]);
            }
        }
        return count + 1;
    }

    public static void longestWord(Node root,StringBuilder temp){
        if(root == null){
            return;
        }
        for(int i  =0 ;i <26 ; i++){
            if(root.children[i] != null && root.children[i].eow == true){
                char ch = (char)(i + 'a');
                temp.append(ch);
                if(temp.length() >  ans.length()){
                    ans = temp.toString();
                }
                longestWord(root.children, temp);
                temp.deleteCharAt(temp.length() - 1);
            }
        }
    }

    public static void main(String[] args) {
        // String words[] = {"i","like","sam","samsung","mobile","ice"};
        // String key = "ilikesamsung";

        // for(int i = 0; i < words.length; i++){
        //     insert(words[i]);
        // }
        // System.out.println(wordbreak(key));
        // String arr[] = {"zebra","dog","duck","dove"};
        // for(int i = 0; i < arr.length; i++){
        //         insert(arr[i]);
        //  }
        // root.freq = -1;
        // findprefix(root, "");

        // String arr[] = {"apple","app","mango","man","women"};
        // String prefix = "app";
        // String prefix2 = "moon";
        // for(int i = 0; i < arr.length; i++){
        //         insert(arr[i]);
        //  }

        // System.out.println(startWith(prefix2));
        
        // String str = "ababa";
        // //suffix -> insert in trie

        // for(int i = 0; i <str.length(); i++){
        //     String suffix = str.substring(i);
        //     insert(suffix);
        // }
        // System.out.println(countNode(root));


        String words[] = {"a","app","appl","apply","apple","bannana"};

        for(int i = 0; i <words.length; i++){
            insert(words[i]);
        }
        longestWord(root, new StringBuilder(""));
        System.out.println(ans);


    }
}
