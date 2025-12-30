public class D{ // print in range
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

    public static void printInRange(Node root, int X, int Y){
        if(root == null){
            return;
        }

        if(X <= root.data && root.data <= Y){
            printInRange(root.left,X,Y);
            System.out.print(root.data + " ");
            printInRange(root.right,X,Y);
        }

        else if(X > root.data){ // we will go to right subtree
            printInRange(root.right,X,Y);
        } 

        else{ // Y < root.data
            printInRange(root.left,X,Y);
        }

    }

    public static void main(String[] args){
        int values[] = {8, 5, 3, 1, 4, 6, 10, 11, 14};
        Node root = null;

        for(int i=0; i<values.length; i++){
            root = insert(root,values[i]);
        }

        inorder(root);
        System.out.println();
        printInRange(root,6,10);

    }
}

// 1 3 4 5 6 8 10 11 14 
// 6 8 10 