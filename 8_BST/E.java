import java.util.ArrayList;

public class E{ // root to leaf paths
    static class Node{
        int data;
        Node left;
        Node right;

        Node(int data){
            this.data = data;
        }
    }

    public static void inorder(Node root){
        if(root == null){
            return;
        }
        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    public static Node insert(Node root,int val){
        if(root == null){
            root = new Node(val);
            return root;
        }

        if(val < root.data){
           root.left = insert(root.left,val); 
        }

        else{ //val > root.data
            root.right = insert(root.right,val);
        }
        
        return root;
    } 

    public static void printPath(ArrayList<Integer> path){
    
        for(int i=0; i<path.size(); i++){
            System.out.print(path.get(i) + "->");
        }
        System.out.println("null");
    }

    public static void printRoot2Leaf(Node root, ArrayList<Integer> path){
        if(root == null){
            return;
        }

        path.add(root.data);
        
        if(root.left == null && root.right == null){    // leaf node reached
            printPath(path);
        }
        else{
            printRoot2Leaf(root.left, path);
            printRoot2Leaf(root.right, path);
        }

        path.remove(path.size()-1);

    }

    public static void main(String[] args){
        int values[] = {8, 5, 3, 6, 10, 11, 14};
        Node root = null;

        for(int i=0; i<values.length; i++){
            root = insert(root,values[i]);
        }

        printRoot2Leaf(root, new ArrayList<>());

    }
}

// 8->5->3->null
// 8->5->6->null
// 8->10->11->14->null

// the approach to this problem [will be preorder type] , we will add the root first and then call recursively
// to left subtree and continue to add root data then as soon as we find leaf node we will call print path function 
// print path function prints the whole path from root to leaf node
// then while backtracking from leaf node to its parent we will remove leaf node 
// while backtracking we will delete previous/child node 
