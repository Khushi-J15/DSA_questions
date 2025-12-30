class Node {
    int data;
    Node left;
    Node right;

    Node(int data){
        this.data = data;
        this.left = left;
        this.right = right;
    }
}

class K3{

     int index = -1;
        public Node buildTree(int node[]){
            index++;
            if(node[index] == -1){
                return null; // leaf node
            }

            Node newNode = new Node(node[index]);
            // System.out.println(newNode.data);

            newNode.left = buildTree(node);
            newNode.right = buildTree(node);
            return newNode;
        }

        public static boolean isIdentical(Node root, Node subroot){
        if(root == null && subroot == null){
            return true;
        }

        if(root == null || subroot == null){
            return false;
        }

        if(root.data == subroot.data){
            return isIdentical(root.left, subroot.left) && isIdentical(root.right, subroot.right);
        }
        return false;
    }

    public static boolean isSubtree(Node root, Node subroot){
        if(subroot == null){
            return true; // when subroot is null || subroot,root both are null..
        }
        if(root == null){ // means our subroot is having values
            return false;
        }
        
        if(root.data == subroot.data){
            if(isIdentical(root,subroot)){
                return true;
            }
        }
        return isSubtree(root.left, subroot) || isSubtree(root.right, subroot); 
    }
    

    public static void main(String[] args){
        int[] nodes = {1, 2, 4, -1, -1, 5, -1, -1, 3, -1, 6, -1, -1};
        K3 tree = new K3();

        int[] subnodes = {2, 4, -1, -1, 4, -1, -1};
        K3 tree2 = new K3();

        Node root = tree.buildTree(nodes);
        Node subroot = tree2.buildTree(subnodes);

        boolean flag = isSubtree(root,subroot);
        if(flag){
            System.out.println("It's a subtree");
        }
        else{
            System.out.println("It's not a subtree");
        }
        
    }
}    
    // It's not a subtree


        // tree 
        //     1
        //   /   \
        //  2     3
        // / \     \
        // 4   5     6

        
        // subtree
        //  2     
        // / \     
        // 4   4 
       