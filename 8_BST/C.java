public class C{ // deleting in a bst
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

    public static Node delete(Node root, int val){
        if(val < root.data){
            root.left = delete(root.left, val);
        }
        else if(val > root.data){
            root.right = delete(root.right, val);
        }
        else{ // val == root.data
            //case 1 : we are deleting a leaf node
            if(root.left == null && root.right == null){
                return null; // returning null to root's parent jisse ki parent null ko as a child attach krega..
            } 
            else if(root.right == null){
                return root.left;
            }
            else if(root.left == null){
                return root.right;
            }
            Node iS = inorderSuccessor(root.right);
            root.data = iS.data; // copying inorder successor data to root data 
            root.right = delete(root.right,iS.data); 

        }
        return root;
    }
// we are searching for leftmost child in right subtree ==> inorder successor
    public static Node inorderSuccessor(Node root){
        while(root.left != null){ // jab tk leftmost child nhi mil jata
            root = root.left;
        }
        return root;
    }


    public static void main(String[] args){
        int values[] = {8, 5, 3, 1, 4, 6, 10, 11, 14};
        Node root = null;

        for(int i=0; i<values.length; i++){
            root = insert(root,values[i]);
        }

        inorder(root);
        System.out.println();

        delete(root,5);
        inorder(root);

    }
}

//delete 4 :  which is leaf node 
// 1 3 4 5 6 8 10 11 14 
// 1 3 5 6 8 10 11 14 

//         8
//        / \
//       5   10
//      / \    \
//     3   6   11   
//    / \       \   
//   1   4       14

// delete 10 : which has single child
// 1 3 4 5 6 8 10 11 14 
// 1 3 4 5 6 8 11 14 

// delete 5 : which has two childs { find inorder successor and replace with it }
// 1 3 4 5 6 8 10 11 14 
// 1 3 4 6 8 10 11 14