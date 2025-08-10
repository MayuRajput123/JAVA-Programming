

public class permutation {

    public static void permutation(String str, String ans) {
        // Base Case
        if (str.length() == 0) {
            System.out.println(ans);
            return;
        }

        // Recursive Case
        for (int i = 0; i < str.length(); i++) {
            // Extract the current character
            char ch = str.charAt(i);
            // Create a new string excluding the current character
            String newStr = str.substring(0, i) + str.substring(i + 1);
            // Recursive call
            permutation(newStr, ans + ch);
        }
    }

    public static void main(String[] args) {
        String str = "abc";
        permutation(str, "");
    }
}
