public class B{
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

    public static boolean search(Node root,int key){
        if(root == null){
            return false;
        }

        if(root.data == key){
            return true;
        }

        else if(key < root.data){
            return search(root.left,key);
        }

        else{ // key > root.data
            return search(root.right,key);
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

        if(search(root,19)){
            System.out.println("found");
        }
        else{
            System.out.println("not found");
        }
    }
}

// 1 3 4 5 6 8 10 11 14 
// not found