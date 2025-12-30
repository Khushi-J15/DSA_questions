import java.util.ArrayList;

public class F{ // find min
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

    public static int searchMin(Node root){
        if(root == null){
            return -1;
        }

        while(root.left != null){
            root = root.left;
        }

        return root.data;
    }

    public static void main(String[] args){
        int values[] = {8, 5, 3, 6, 10, 11, 14};
        Node root = null;

        for(int i=0; i<values.length; i++){
            root = insert(root,values[i]);
        }

        int min = searchMin(root);
        System.out.println(min);
    }
} //3 