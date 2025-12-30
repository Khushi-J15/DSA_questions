class I{ // this approach of finding diameter is O(n^2) 
// since from one recursive function we are calling another recursive function
    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data){
            this.data = data;
            this.left = left;
            this.right = right;
        }
    }

    static class BinaryTree{

        static int index = -1;
        public static Node buildTree(int nodes[]){
            index++;
            if(nodes[index] == -1){
                return null; // leaf node
            }

            Node newNode = new Node(nodes[index]);
            // System.out.println(newNode.data);

            newNode.left = buildTree(nodes);
            newNode.right = buildTree(nodes);
            return newNode;
        }
    }

    public static int height(Node root){
        if(root == null){
            return 0;
        }

        int leftHeight = height(root.left); // this will calculate left subtree height
        int rightHeight = height(root.right); // this will calculate right subtree height

        // we'll select out of the two left subtree height or right subtree height whichever is greater [ add root node to it ]....
        return Math.max(leftHeight , rightHeight) + 1; // +1 becoz we have to add that root node also in final height
    }

    public static int diameter(Node root){
        if(root == null){
            return 0;
        }

        int diam1 = diameter(root.left);
        int diam2 = diameter(root.right);
        int diam3 = height(root.left) + height(root.right) + 1; // here we are calling function for calculating height..

        return Math.max(Math.max(diam1,diam2) , diam3);
    }

    public static void main(String[] args){
        int[] nodes = {1, 2, 4, -1, -1, 5, -1, -1, 3, -1, 6, -1, -1};
        BinaryTree tree = new BinaryTree();

        Node root = tree.buildTree(nodes);
        int dia= diameter(root); // diameter means no of nodes that lie in the longest distance between two nodes..
        System.out.println("the diameter of tree is : " + dia);
    }
}
// the diameter of tree is : 5

//     1
//   /   \
//  2     3
// / \     \
// 4   5     6