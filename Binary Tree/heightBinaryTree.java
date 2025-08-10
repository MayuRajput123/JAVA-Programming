import java.util.*;

public class heightBinaryTree {
    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    public static int height(Node root){
        if(root == null){
            return 0;
        }

        int lh = height(root.left);
        int rh = height(root.right);
        return  Math.max(lh,rh) + 1;
    }

    //Count of nodes

    public static int count(Node root){
        if(root == null){
            return 0;
        }
        int lcount = count(root.left);
        int rcount = count(root.right);
        return lcount + rcount + 1;
    }

    //sum of nodes
    public static int sum(Node root){
        if(root == null){
            return 0;
        }
        int lsum = sum(root.left);
        int rsum = sum(root.right);
        return lsum + rsum + root.data;

    }
        //Diameter of tree
        // Approach 1
        //T.C = O(n^2)
    public static int Diameter(Node root){
        if(root == null){
            return 0;
        }

        int lD = Diameter(root.left);
        int lH = height(root.left);
        int rD = Diameter(root.right);
        int rH = height(root);

        int selfD = lH + rH +1;

        return Math.max(selfD,Math.max(rD, lD)); 
    }

    //Diameter of tree
        // Approach 2
        //T.C = O(n)

        static class Info{
            int diam ;
            int ht;

            public Info(int diam ,int ht){
                this.diam = diam;
                this.ht = ht;
            }
        }
        public static Info Diameter2(Node root){
            if(root == null){
                return new Info(0, 0);
            }
            Info leftInfo = Diameter2(root.left);
            Info rightInfo = Diameter2(root.right);

            int diam = Math.max(Math.max(leftInfo.diam, rightInfo.diam),leftInfo.ht+rightInfo.ht);
            int ht = Math.max(leftInfo.ht, rightInfo.ht) +1 ;

            return new Info(diam, ht);
        }

    //Sutree of another tree
    public static boolean isIdentical(Node node,Node subRoot){
        if(node == null && subRoot == null){
            return true;
        }
        else if(node == null || subRoot == null || node.data != subRoot.data){
            return false;
        }
        if(!isIdentical(node.left, subRoot.left)){
            return false;
        }
        if(!isIdentical(node.right, subRoot.right)){
            return false;
        }
        return true;
    }

    public static boolean issubtree(Node root,Node subRoot){
        if(root == null){
            return false;
        }
        if(root.data == subRoot.data){
            if(isIdentical
            (root,subRoot)){
                return true;
            }
        }

        boolean leftAns = issubtree(root.left, subRoot); //subtree -> true
        boolean rightAns = issubtree(root.right, subRoot);
        return leftAns || rightAns;
    }
    //Top View of the tree

  
    
    
        static class Info2 {
            Node node;
            int hD;
    
            public Info2(Node node, int hD) {
                this.node = node;
                this.hD = hD;
            }
        }
    
        public static void topView(Node root) {
            if (root == null) {
                return; // Ensure method exits if tree is empty
            }
    
            // Level Order Traversal
            Queue<Info2> q = new LinkedList<>();
            HashMap<Integer, Node> map = new HashMap<>();
            int min = 0, max = 0;
    
            q.add(new Info2(root, 0));
    
            while (!q.isEmpty()) {
                Info2 curr = q.remove();
    
                // Add to the map if horizontal distance (hD) is seen for the first time
                if (!map.containsKey(curr.hD)) {
                    map.put(curr.hD, curr.node);
                }
    
                // Traverse left subtree
                if (curr.node.left != null) {
                    q.add(new Info2(curr.node.left, curr.hD - 1));
                    min = Math.min(min, curr.hD - 1);
                }
    
                // Traverse right subtree
                if (curr.node.right != null) {
                    q.add(new Info2(curr.node.right, curr.hD + 1));
                    max = Math.max(max, curr.hD + 1);
                }
            }
    
            // Print nodes from the map in order of horizontal distance
            for (int i = min; i <= max; i++) {
                System.out.print(map.get(i).data + " ");
            }
        }

        //Binary tree part 3

        //kth level of a tree

        public static void kthLevel(Node root,int level,int k){
            if(root == null){
                return;
            }
            if(level == k){
                System.out.print(root.data+" ");
                return;
            }
            kthLevel(root.left, level + 1, k);
            kthLevel(root.right, level + 1, k);

        }

        //lowest common ancestor


        public static boolean getpath(Node root,int n,ArrayList<Node>path){
            if(root == null){
                return false;
            }
            path.add(root);

            if(root.data == n){
                return true;
            }
            boolean foundleft = getpath(root.left, n, path);
            boolean foundright = getpath(root.right, n, path);

            if(foundleft || foundright){
                return true;
            }
            path.remove(path.size() - 1);
            return false;
        }
        public static Node LCA(Node root,int n1 ,int n2){
            ArrayList<Node> path1 = new ArrayList<>();
            ArrayList<Node> path2  = new ArrayList<>();

            getpath(root,n1,path1);
            getpath(root,n2,path2);

            int i = 0;
            for(; i < path1.size() && i < path2.size(); i++){
                if(path1.get(i) != path2.get(i)){
                    break;
                }
            }
               //lca = i -1
            Node LCA = path1.get(i-1);
            return LCA;
        }

        public static Node lca(Node root, int n1,int n2){
            
            if(root == null || root.data == n1 || root.data == n2){
                return root;
            }

            Node leftlca = lca(root.left, n1, n2);
            Node rightlca = lca(root.right, n1, n2);

            if(rightlca == null){
                return leftlca;
            }
            
            if(leftlca == null){
                return rightlca;
            }

            return root;
        }

        //minimum dist between nodes

        public static int lcaDist(Node root, int n){
            if(root == null){
                return -1;
            }

            if(root.data == n){
                return 0;
            }

            int leftDist = lcaDist(root.left, n);
            int rightDist = lcaDist(root.right, n);

            if(leftDist == -1 && rightDist == -1){
                return -1;
            }else if(leftDist == -1){
                return rightDist + 1;
            }else{
                return leftDist + 1;
            }
        }
        public static int minDist(Node root ,int n1,int n2){
            Node lca = lca(root, n1, n2);
            int dist1 = lcaDist(lca,n1);
            int dist2 = lcaDist(lca, n2);

            return dist1 + dist2;
        }

        // kth ancestor
        public static int kAncestor(Node root,int n,int k){
            if(root == null){
                return -1;
            }
            if(root.data == n){
                return 0;
            }

            int leftDist = kAncestor(root.left, n, k);
            int rightDist = kAncestor(root.right, n, k);

            if(leftDist == -1 && rightDist == -1){
                return -1;
            }

            int max = Math.max(leftDist ,rightDist);
            if(max + 1 == k){
                System.out.println(root.data);
            }
            return max + 1;

        }

        //trnsform to sumtree

        public static int transformSumTree(Node root){
            if(root == null){
                return 0;
            }
            
            int leftChild = transformSumTree(root.left);    
            int rightChild = transformSumTree(root.right);            
        

            int data = root.data;

            int newLeft = root.left == null?0:root.left.data;
            int newright = root.right == null?0:root.right.data;

            root.data =newLeft + leftChild + newright + rightChild;
            return data;
        }

        public static void preOrder(Node root){
            if(root == null){
                return;
            }
            System.err.print(root.data+" ");
            preOrder(root.left);
            preOrder(root.right);
        }
    public static void main(String args[]){
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.left = new Node(6);
        root.right.right = new Node(7);

        // System.out.println(height(root));
        // System.out.println(count(root));
        // System.out.println(sum(root));
        // System.out.println(Diameter(root));
        // System.out.println(Diameter2(root).diam);

        Node subRoot = new Node(2);
        subRoot.left = new Node(4);
        //subRoot.right = new Node(5);

        // System.out.println(issubtree(root,subRoot));
        // topView(root);
        // int k = 3;
        // kthLevel(root, 1, k);
        int n1 = 4;
        int n2 = 7;
        //System.out.println(lca(root, n1, n2).data);
       // System.out.println(minDist(root, n1, n2));

        //System.out.println(kAncestor(root, 5, 2));
       transformSumTree(root) ;
        preOrder(root );
    }
}
